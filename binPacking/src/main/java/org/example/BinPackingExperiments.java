import io.jenetics.*;
import io.jenetics.engine.Engine;
import io.jenetics.engine.EvolutionResult;
import io.jenetics.util.Factory;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;

public class BinPackingExperiments {

    private static final Truck TRUCK = new Truck(100, 100, 200, 500.0);
    private static final List<Box> BOXES = generateSampleBoxes(40);
    private static final int GENERATIONS = 500;
    private static final int RUNS = 10;

    public static void main(String[] args) {
        System.out.println("Rozpoczynam eksperymenty (to może potrwać kilkanaście sekund)...\n");

        // Eksperyment 1: Konfiguracja bazowa (10 uruchomień + zapis wykresu zbieżności)
        runExperiment("Konfiguracja bazowa (Pop=100, Mut=0.05, Cross=0.7)", 100, 0.7, 0.05, true);

        // Eksperyment 2: Wyższa mutacja (porównanie parametrów)
        runExperiment("Wyższa mutacja (Pop=100, Mut=0.20, Cross=0.7)", 100, 0.7, 0.20, false);

        // Eksperyment 3: Mniejsza populacja (porównanie parametrów)
        runExperiment("Mniejsza populacja (Pop=30, Mut=0.05, Cross=0.7)", 30, 0.7, 0.05, false);
    }

    private static void runExperiment(String name, int popSize, double crossProb, double mutProb, boolean saveCsv) {
        double[] bestResults = new double[RUNS];
        double[] avgBestPerGen = new double[GENERATIONS];
        double[] avgMeanPerGen = new double[GENERATIONS];
        double[] avgWorstPerGen = new double[GENERATIONS];

        long startTime = System.currentTimeMillis();

        for (int r = 0; r < RUNS; r++) {
            Factory<Genotype<EnumGene<Integer>>> gtf = Genotype.of(
                    PermutationChromosome.ofInteger(BOXES.size())
            );

            Engine<EnumGene<Integer>, Double> engine = Engine
                    .builder(BinPackingExperiments::fitness, gtf)
                    .populationSize(popSize)
                    .selector(new TournamentSelector<>(3))
                    .alterers(
                            new PartiallyMatchedCrossover<>(crossProb),
                            new SwapMutator<>(mutProb)
                    )
                    .build();

            Phenotype<EnumGene<Integer>, Double> best = engine.stream()
                    .limit(GENERATIONS)
                    .peek(res -> {
                        int gen = (int) res.generation() - 1;
                        if (gen >= 0 && gen < GENERATIONS) {
                            avgBestPerGen[gen] += res.bestFitness();
                            double genMean = res.population().stream()
                                    .mapToDouble(Phenotype::fitness)
                                    .average()
                                    .orElse(0.0);
                            double genWorst = res.population().stream()
                                    .mapToDouble(Phenotype::fitness)
                                    .min()
                                    .orElse(0.0);
                            avgMeanPerGen[gen] += genMean;
                            avgWorstPerGen[gen] += genWorst;
                        }
                    })
                    .collect(EvolutionResult.toBestPhenotype());

            bestResults[r] = best.fitness();
        }

        long elapsedMs = System.currentTimeMillis() - startTime;

        // Obliczenie statystyk
        double min = Arrays.stream(bestResults).min().orElse(0);
        double max = Arrays.stream(bestResults).max().orElse(0);
        double mean = Arrays.stream(bestResults).average().orElse(0);
        double variance = Arrays.stream(bestResults)
                .map(v -> Math.pow(v - mean, 2))
                .average()
                .orElse(0);
        double stdDev = Math.sqrt(variance);

        double maxPercent = (max / TRUCK.volume()) * 100.0;
        double meanPercent = (mean / TRUCK.volume()) * 100.0;
        double minPercent = (min / TRUCK.volume()) * 100.0;

        System.out.println("=== " + name + " ===");
        System.out.printf("Najlepszy (Max):   %.0f cm3 (%.2f%% wypełnienia) %n", max, maxPercent);
        System.out.printf("Średni (Mean):     %.0f cm3 (%.2f%% wypełnienia) %n", mean, meanPercent);
        System.out.printf("Najgorszy (Min):   %.0f cm3 (%.2f%% wypełnienia)%n", min, minPercent);
        System.out.printf("Odchylenie std.:   %.2f cm3 %n ", stdDev);
        System.out.printf("Średni czas 1 ur.: %.2f s%n%n", (elapsedMs / 1000.0) / RUNS);

        // Zapis danych do wykresu zbieżności (CSV dla Excela)
        if (saveCsv) {
            saveConvergenceToCsv("zbieznosc.csv", avgBestPerGen, avgMeanPerGen, avgWorstPerGen);
        }
    }

    private static void saveConvergenceToCsv(String filename, double[] sumBest, double[] sumMean, double[] sumWorst) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            pw.println("Pokolenie;Najlepszy_Fitness;Sredni_Fitness;Najgorszy_Fitness;Wypelnienie_Procent");
            for (int g = 0; g < GENERATIONS; g++) {
                double bestAvg = sumBest[g] / RUNS;
                double meanAvg = sumMean[g] / RUNS;
                double worstAvg = sumWorst[g] / RUNS;
                double percent = (bestAvg / TRUCK.volume()) * 100.0;
                pw.printf(Locale.forLanguageTag("pl-PL"), "%d;%.2f;%.2f;%.2f;%.2f%n", g + 1, bestAvg, meanAvg, worstAvg, percent);
            }
            System.out.println("-> Zapisano dane do wykresu w pliku: " + filename + "\n");
        } catch (IOException e) {
            System.err.println("Błąd zapisu pliku CSV: " + e.getMessage());
        }
    }

    // --- Funkcja przystosowania i dekoder BLB ---
    private static double fitness(Genotype<EnumGene<Integer>> gt) {
        List<PlacedBox> placed = packBoxes(gt);
        return placed.stream().mapToDouble(pb -> pb.box().volume()).sum();
    }

    private static List<PlacedBox> packBoxes(Genotype<EnumGene<Integer>> gt) {
        List<PlacedBox> placed = new ArrayList<>();
        List<int[]> candidatePoints = new ArrayList<>();
        candidatePoints.add(new int[]{0, 0, 0});

        double currentWeight = 0.0;
        for (EnumGene<Integer> gene : gt.chromosome()) {
            Box box = BOXES.get(gene.allele());
            if (currentWeight + box.weight() > TRUCK.maxWeight()) continue;

            candidatePoints.sort(Comparator.comparingInt((int[] p) -> p[1])
                    .thenComparingInt(p -> p[2])
                    .thenComparingInt(p -> p[0]));

            boolean isPlaced = false;
            for (int[] point : candidatePoints) {
                int px = point[0], py = point[1], pz = point[2];
                for (int[] rot : box.getRotations()) {
                    int rw = rot[0], rh = rot[1], rd = rot[2];
                    if (canPlace(px, py, pz, rw, rh, rd, placed)) {
                        placed.add(new PlacedBox(box, px, py, pz, rw, rh, rd));
                        currentWeight += box.weight();
                        candidatePoints.add(new int[]{px + rw, py, pz});
                        candidatePoints.add(new int[]{px, py + rh, pz});
                        candidatePoints.add(new int[]{px, py, pz + rd});
                        isPlaced = true;
                        break;
                    }
                }
                if (isPlaced) break;
            }
        }
        return placed;
    }

    private static boolean canPlace(int x, int y, int z, int w, int h, int d, List<PlacedBox> placed) {
        if (x + w > TRUCK.width() || y + h > TRUCK.height() || z + d > TRUCK.depth()) return false;
        for (PlacedBox pb : placed) {
            if (pb.overlaps(x, y, z, w, h, d)) return false;
        }
        return true;
    }

    private static List<Box> generateSampleBoxes(int count) {
        Random rand = new Random(42);
        List<Box> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            int w = 20 + rand.nextInt(35);
            int h = 20 + rand.nextInt(35);
            int d = 20 + rand.nextInt(45);
            double weight = 5 + rand.nextInt(25);
            list.add(new Box(i, w, h, d, weight));
        }
        return list;
    }
}