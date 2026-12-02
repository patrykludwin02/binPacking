import io.jenetics.*;
import io.jenetics.engine.Engine;
import io.jenetics.engine.EvolutionResult;
import io.jenetics.util.Factory;

import java.util.*;

public class BinPackingApp {

    // Wymiary ciężarówki: 100x100x200 cm, max waga 500 kg
    private static final Truck TRUCK = new Truck(100, 100, 200, 500.0);
    private static final List<Box> BOXES = generateSampleBoxes(40);

    public static void main(String[] args) {
        // 1. Definicja genotypu (permutacja indeksów paczek)
        Factory<Genotype<EnumGene<Integer>>> gtf = Genotype.of(
                PermutationChromosome.ofInteger(BOXES.size())
        );

        // 2. Konfiguracja silnika ewolucyjnego (parametry z Rozdziału 3)
        Engine<EnumGene<Integer>, Double> engine = Engine
                .builder(BinPackingApp::fitness, gtf)
                .populationSize(100)
                .selector(new TournamentSelector<>(3))
                .alterers(
                        new PartiallyMatchedCrossover<>(0.7),
                        new SwapMutator<>(0.05)
                )
                .build();

        // 3. Uruchomienie ewolucji na 500 pokoleń
        Phenotype<EnumGene<Integer>, Double> best = engine.stream()
                .limit(500)
                .collect(EvolutionResult.toBestPhenotype());

        // 4. Wyświetlenie wyników
        List<PlacedBox> finalPacking = packBoxes(best.genotype());
        double filledVolume = best.fitness();
        double fillPercent = (filledVolume / TRUCK.volume()) * 100.0;

        System.out.println("=== NAJLEPSZE ZNALEZIONE ROZWIĄZANIE ===");
        System.out.printf("Załadowano paczek: %d / %d%n", finalPacking.size(), BOXES.size());
        System.out.printf("Wykorzystana objętość: %.0f / %d (%.2f%%)%n", filledVolume, TRUCK.volume(), fillPercent);
    }

    // Funkcja przystosowania (Fitness) - suma objętości załadowanych paczek
    private static double fitness(Genotype<EnumGene<Integer>> gt) {
        List<PlacedBox> placed = packBoxes(gt);
        return placed.stream().mapToDouble(pb -> pb.box().volume()).sum();
    }

    // Dekoder Bottom-Left-Back (BLB)
    private static List<PlacedBox> packBoxes(Genotype<EnumGene<Integer>> gt) {
        List<PlacedBox> placed = new ArrayList<>();
        // Lista potencjalnych punktów wstawienia (x, y, z)
        List<int[]> candidatePoints = new ArrayList<>();
        candidatePoints.add(new int[]{0, 0, 0});

        double currentWeight = 0.0;
        Chromosome<EnumGene<Integer>> chromosome = gt.chromosome();

        for (EnumGene<Integer> gene : chromosome) {
            Box box = BOXES.get(gene.allele());

            // Sprawdzenie ograniczenia wagowego
            if (currentWeight + box.weight() > TRUCK.maxWeight()) {
                continue;
            }

            // Sortowanie punktów: najpierw najniżej (Y), potem najgłębiej (Z), potem najbardziej na lewo (X)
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

                        // Dodanie 3 nowych punktów ekstremalnych wokół nowej paczki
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
        // Czy mieści się w granicach ciężarówki
        if (x + w > TRUCK.width() || y + h > TRUCK.height() || z + d > TRUCK.depth()) {
            return false;
        }
        // Czy nie koliduje z żadną inną paczką
        for (PlacedBox pb : placed) {
            if (pb.overlaps(x, y, z, w, h, d)) {
                return false;
            }
        }
        return true;
    }

    // Generator deterministycznego zestawu paczek (stałe ziarno = powtarzalne eksperymenty)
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