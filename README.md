# **Optymalizacja przestrzennego załadunku pojazdu kurierskiego (3D Bin Packing Problem)** 

Zasada działania, obszary zastosowań, biblioteki programistyczne, zastosowanie do wybranego problemu optymalizacyjnego oraz eksperymenty 

Jakub Maszadro, Patryk Ludwin 

WSZiB, 2026 

## **1. Zasada działania i zastosowania** 

Algorytmy ewolucyjne to rodzina heurystycznych metod optymalizacji, których działanie jest bezpośrednio inspirowane mechanizmami naturalnej ewolucji biologicznej, takimi jak dziedziczenie, mutacja, dobór naturalny oraz krzyżowanie [1]. Podstawową ideą tych algorytmów jest utrzymywanie i modyfikowanie populacji potencjalnych rozwiązań danego problemu, która z biegiem czasu ulega stopniowej poprawie. 

Zasada działania algorytmu ewolucyjnego opiera się na iteracyjnym powtarzaniu następujących po sobie kroków [2]: 

- **Inicjalizacja:** Generowana jest początkowa populacja osobników, najczęściej w sposób losowy. Każdy osobnik reprezentuje pojedyncze, potencjalne rozwiązanie problemu zakodowane w postaci tak zwanego genotypu (chromosomu). 

- **Ocena:** Każdy osobnik w populacji jest oceniany za pomocą funkcji przystosowania (fitness function). Zwraca ona wartość liczbową określającą, jak dobrym i pożądanym rozwiązaniem problemu jest dany osobnik [1, 2]. 

- **Selekcja:** Na podstawie wartości funkcji przystosowania wybierane są osobniki, które wezmą udział w procesie reprodukcji. Jednostki lepiej przystosowane mają większą szansę na przetrwanie i przekazanie swoich cech, co symuluje zjawisko doboru naturalnego [1]. 

- **Reprodukcja (Krzyżowanie i mutacja):** Wybrane osobniki rodzicielskie są poddawane działaniu operatorów genetycznych. Krzyżowanie (rekombinacja) polega na wymianie części informacji genetycznej między rodzicami w celu utworzenia potomstwa. Mutacja natomiast wprowadza do genotypu drobne, losowe zmiany. Zapobiega to przedwczesnej zbieżności algorytmu i pozwala na eksplorację zupełnie nowych obszarów przestrzeni rozwiązań [2]. 

- **Sukcesja:** Nowo wygenerowane potomstwo zastępuje starą populację (w całości lub częściowo), tworząc nową generację gotową do kolejnej oceny. 

Proces ten jest powtarzany do momentu spełnienia kryterium stopu, którym najczęściej jest osiągnięcie z góry ustalonej liczby pokoleń, upłynięcie określonego czasu lub brak poprawy najlepszego osobnika przez ustaloną liczbę iteracji. 

##### **Obszary zastosowań** 

Dzięki swojej uniwersalności i odporności na wpadanie w ekstrema lokalne, algorytmy ewolucyjne znajdują zastosowanie w wielu dziedzinach, szczególnie tam, gdzie przestrzeń poszukiwań jest zbyt duża dla klasycznych metod analitycznych [2]. Do głównych obszarów zastosowań należą: 

1. **Logistyka i optymalizacja przestrzenna:** Planowanie optymalnych tras pojazdów, problem komiwojażera oraz problem optymalnego załadunku pozwalający maksymalizować wykorzystanie przestrzeni ładunkowej [3]. 

2. **Harmonogramowanie:** Tworzenie złożonych grafików pracy personelu uwzględniających miękkie i twarde ograniczenia, planowanie procesów produkcyjnych oraz układanie planów zajęć. 

3. **Inżynieria:** Generowanie optymalnych konstrukcji i projektowanie obwodów elektronicznych. 

## **2. Biblioteki programistyczne** 

Rozwiązanie problemu optymalizacji przestrzennego załadunku pojazdu kurierskiego (3D Bin Packing Problem) wymaga zastosowania wydajnych narzędzi do implementacji algorytmów ewolucyjnych. Zgodnie z wytycznymi projektu, poniżej przedstawiono analizę trzech wybranych 

bibliotek programistycznych: **DEAP** , **Jenetics** oraz **Watchmaker Framework (Java)** . W projekcie wykorzystywać będziemy bibliotekę **Jenetics** w środowisku **IntelliJ IDEA** . 

#### **DEAP (Distributed Evolutionary Algorithms in Python)** 

**1. Instalacja** : Biblioteka jest oficjalnie dostępna w repozytorium PyPI. Instalację przeprowadza się za pomocą standardowego menedżera pakietów, wywołując polecenie **pip install deap** w środowisku Python 

**2. Możliwości i dostępne algorytmy** : DEAP to elastyczny framework wspierający szeroki wachlarz technik, w tym klasyczne algorytmy genetyczne, programowanie genetyczne, strategie ewolucyjne oraz optymalizację rojem cząstek (PSO). DEAP działa jak zestaw gotowych klocków. Użytkownik może z nich łatwo złożyć własny algorytm. 

**3. Zalety** : Jest bardzo przyjazny i prosty w użyciu. Świetnie współpracuje z popularnymi narzędziami do analizy danych (np. NumPy, Pandas). Pozwala na szybkie stworzenie i przetestowanie pierwszego działającego programu. 

**4. Wady** : Python z zasady działa wolniej niż np. Java. Z tego powodu DEAP może potrzebować więcej czasu na znalezienie optymalnego rozwiązania w bardzo skomplikowanych problemach, które wymagają ogromnej liczby obliczeń. 

#### **Jenetics (Java Genetic Algorithm Library)** 

**1. Instalacja** : Biblioteka jest w pełni kompatybilna z nowoczesnymi środowiskami programistycznymi, takimi jak IntelliJ IDEA. Instalacja sprowadza się do dodania zależności w systemie zarządzania projektem. W przypadku systemu Maven, w pliku pom.xml należy dodać wpis: 

<dependency><groupId>io.jenetics</groupId> 

<artifactId>jenetics</artifactId><version>7.2.0</version></dependency> 

**2. Możliwości i dostępne algorytmy** : Jenetics oferuje implementację algorytmów genetycznych, programowania ewolucyjnego i algorytmów wielokryterialnych. Architektura frameworka kładzie nacisk na wyraźne oddzielenie definicji problemu optymalizacyjnego od samego silnika ewolucyjnego operującego na genotypach. 

**3. Zalety:** Bardzo wysoka wydajność wynikająca z mechanizmów języka Java, co jest kluczowe przy przetwarzaniu rozbudowanych populacji i trójwymiarowych reprezentacji genotypów. Narzędzie oferuje silne typowanie, niezmienność struktur danych oraz bezproblemowe zrównoleglenie obliczeń wielowątkowych, skracające czas ewaluacji osobników. 

**4. Wady:** Wymaga dobrej znajomości programowania obiektowego i funkcyjnego w Javie. Konfiguracja początkowej struktury algorytmu i definicji chromosomów wiąże się z koniecznością napisania większej ilości kodu bazowego w porównaniu do języków skryptowych. 

#### **Watchmaker Framework (Java)** 

**1. Instalacja:** Podobnie jak w przypadku Jenetics, biblioteka jest w pełni kompatybilna ze środowiskiem IntelliJ IDEA i integruje się ją za pomocą narzędzi do zarządzania projektem. W przypadku systemu Maven, w pliku pom.xml wystarczy umieścić następujący wpis: 

<dependency><groupId>org.uncommons.watchmaker</groupId> 

<artifactId>watchmaker-framework</artifactId><version>0.7.1</version></dependency> 

**2. Możliwości i dostępne algorytmy** : Watchmaker to lekki framework skupiający się na klasycznych i najbardziej podstawowych algorytmach genetycznych. Oferuje gotowe, zorientowane obiektowo mechanizmy, które pozwalają krok po kroku, w bardzo logiczny sposób, zdefiniować cały proces ewolucji – od tworzenia populacji, przez funkcję oceny, aż po operatory selekcji, mutacji i krzyżowania. 

**3. Zalety** : Jest to prawdopodobnie najprostsza w obsłudze biblioteka tego typu dla języka Java. Silnie wykorzystuje typy generyczne, co zapobiega wielu błędom programistycznym już na etapie pisania kodu. Napisany w niej algorytm jest bardzo czytelny i intuicyjny, co ułatwia pełne zrozumienie. 

**4. Wady** : Projekt od dłuższego czasu nie jest rozwijany ani aktualizowany przez twórców. Choć działa stabilnie, brakuje mu pełnej integracji z nowoczesnymi mechanizmami Javy, które ułatwiają współbieżność. Nie oferuje też tak zaawansowanych algorytmów wielokryterialnych jak nowsze frameworki, co przy bardzo złożonych problemach stawia go krok za biblioteką Jenetics. 

## **3. Zaimplementowany algorytm rozwiązujący wybrany problem optymalizacyjny** 

#### **Opis wybranego problemu optymalizacyjnego** 

Rozwiązywanym problemem jest trójwymiarowy problem pakowania (3D Bin Packing Problem) w kontekście optymalizacji przestrzennego załadunku pojazdu kurierskiego. 

Dane wejściowe algorytmu stanowią: 

- Przestrzeń ładunkowa pojazdu o stałych wymiarach: 

   - szerokość _W_ =100 _cm_ , 

   - wysokość _H_ =100 _cm_ , 

   - głębokość _D_ =200 _cm_ (łączna objętość 2000000 _c m_ 3), 

   - maksymalna ładowność _M max_ =500 _kg_ . 

- Zbiór _N_ =40 prostopadłościennych paczek, gdzie każda paczka _i_ opisana jest wymiarami ( _wi ,hi ,di_ ) oraz wagą _mi_ . 

Celem optymalizacji jest wyznaczenie takiej kolejności oraz orientacji układania paczek w przestrzeni ładunkowej, aby **zmaksymalizować łączną objętość załadowanych przesyłek** (procentowe wypełnienie pojazdu), przy spełnieniu twardych ograniczeń: 

1. Każda załadowana paczka musi w całości mieścić się wewnątrz przestrzeni ładunkowej pojazdu. 

2. Paczki nie mogą na siebie nachodzić (brak kolizji w przestrzeni 3D). 

3. Łączna waga załadowanych paczek nie może przekroczyć dopuszczalnej ładowności pojazdu ( _M max_ ). 

#### **Sposób reprezentacji rozwiązania w genotypie osobnika** 

W zaimplementowanym rozwiązaniu (biblioteka **Jenetics 7.2.0** ) pojedynczy osobnik (genotyp) reprezentuje kolejność, w jakiej paczki są pobierane do załadunku. Składa się on z jednego chromosomu permutacyjnego o długości _N_ (równej liczbie paczek): 

G = [p₀, p₁, p₂, ..., pₙ₋₁] 

gdzie każdy gen p  {0, 1, ..., N-1}  jest unikalnym identyfikatorem paczki. Zastosowanieₖ ∈ reprezentacji permutacyjnej gwarantuje, że każda paczka wystąpi w planie załadunku dokładnie raz (wyklucza duplikaty). 

Do przełożenia genotypu na fizyczne współrzędne ( _x , y , z_ ) w przestrzeni 3D wykorzystano deterministyczny dekoder oparty na heurystyce **Bottom-Left-Back (BLB)** z listą punktów ekstremalnych. Dla każdej kolejnej paczki z chromosomu dekoder sprawdza ograniczenie wagowe, sortuje dostępne punkty wstawienia od najniższego (oś _Y_ ), najgłębszego (oś _Z_ ) i najbardziej wysuniętego na lewo (oś _X_ ), a następnie automatycznie testuje wszystkie **6 możliwych ortogonalnych rotacji** paczki, umieszczając ją w pierwszym bezkolizyjnym położeniu. 

#### **Funkcja przystosowania (Fitness Function)** 

Jakość każdego osobnika oceniana jest przez funkcję przystosowania, która zwraca sumę objętości wszystkich paczek poprawnie umieszczonych w pojeździe przez dekoder BLB: 



<!-- Start of picture text -->
❑<br>F ( G )= ∑ ( wi ⋅ hi ⋅ di )<br>i ∈ P załadowane<br><!-- End of picture text -->

Algorytm dąży do maksymalizacji wartości funkcji _F_ ( _G_ ). 

### **Pseudokod algorytmu ewolucyjnego** 

##### _START_ 

**_1._** _Wczytaj wymiary pojazdu (W, H, D, M_max) oraz listę N paczek._ 

**_2._** _Zainicjalizuj losową populację początkową P(0) o liczebności POP_SIZE._ 

_(Każdy osobnik to losowa permutacja indeksów paczek 0..N-1)._ 

**_3._** _t = 0_ 

**_4._** _DOPÓKI t < MAX_GEN:_ 

- _a. DLA KAŻDEGO osobnika G w populacji P(t):_ 

- _Zainicjalizuj listę punktów kandydujących: {(0, 0, 0)} oraz wagę = 0._ 

- _DLA KAŻDEGO indeksu paczki i w permutacji G:_ 

- _JEŻELI (waga + waga_paczki[i]) > M_max: pomiń paczkę._ 

- _Posortuj punkty kandydujące według (Y, Z, X) rosnąco._ 

- _Znajdź pierwszy punkt (px, py, pz) i jedną z 6 rotacji (rw, rh, rd),_ 

_dla których paczka mieści się w pojeździe i nie koliduje z innymi._ 

- _JEŻELI znaleziono miejsce:_ 

- _Dodaj paczkę do listy załadowanych, zwiększ wagę._ 

- _Dodaj 3 nowe punkty ekstremalne:_ 

_(px + rw, py, pz), (px, py + rh, pz), (px, py, pz + rd)._ 

- _Oblicz przystosowanie F(G) jako sumę objętości załadowanych paczek._ 

- _b. Wybierz rodziców za pomocą selekcji turniejowej (rozmiar turnieju = 3)._ 

- _c. Zastosuj operator krzyżowania PMX (Partially Matched Crossover)_ 

- _z prawdopodobieństwem P_CROSS._ 

- _d. Zastosuj operator mutacji SwapMutator (zamiana dwóch genów)_ 

- _z prawdopodobieństwem P_MUT._ 

- _e. Utwórz nową populację P(t + 1)._ 

- _f. t = t + 1_ 

**_5._** _Zwróć najlepszego osobnika z całego przebiegu ewolucji jako optymalny plan załadunku._ 

_KONIEC_ 

#### **Opis słowny działania algorytmu** 

Algorytm rozpoczyna pracę od wygenerowania losowej populacji permutacji, z których każda określa inną kolejność układania paczek. W każdym pokoleniu silnik Jenetics równolegle ocenia wszystkie osobniki, uruchamiając dla każdego z nich dekoder przestrzenny BLB. Następnie osobniki o najwyższej wypełnionej objętości są promowane w procesie selekcji turniejowej (losowane są grupy po 3 osobniki, z których wygrywa najlepszy). 

Wybrani rodzice poddawani są krzyżowaniu PMX (Partially Matched Crossover) – specjalnemu operatorowi dla permutacji, który wymienia fragmenty kolejności paczek między rodzicami, jednocześnie naprawiając ewentualne powtórzenia indeksów. Następnie działa mutacja przez zamianę ( _SwapMutator_ ), która z niewielkim prawdopodobieństwem zamienia miejscami dwie losowe paczki w 

chromosomie, co utrzymuje różnorodność populacji i pozwala na ucieczkę z ekstremów lokalnych. Cały cykl powtarzany jest przez ustaloną liczbę pokoleń. 

#### **Wartości parametrów algorytmu** 

|Parametr|Wartość<br>bazowa|Komentarz / Uzasadnienie|
|---|---|---|
|Liczebność populacji<br>(<br>_populationSize_)|100|Zapewnia dobrą równowagę między<br>różnorodnością genetyczną a krótkim<br>czasem obliczeń (ok. 0,75 s na<br>przebieg). W eksperymentach<br>testowano także wariant mniejszy<br>(30).|
|Liczba pokoleń(<br>_limit_)|500|Kryterium stopu; pozwala<br>algorytmowi na pełną zbieżność dla<br>zestawu 40 paczek.|
|Metoda selekcji (<br>_selector_)|Turniejowa<br>(rozmiar = 3)|Utrzymuje umiarkowaną presję<br>selekcyjną – faworyzuje lepsze<br>układy paczek, nie eliminując zbyt|



|||gwałtownie słabszych osobników.|
|---|---|---|
|Krzyżowanie<br>(<br>_PartiallyMatchedCrossover_)|0,70 (70%)|Operator dedykowany dla permutacji;<br>wysokie prawdopodobieństwo<br>sprzyja łączeniu dobrych podciągów<br>kolejności pakowania.|
|Mutacja(<br>_SwapMutator_)|0,05 (5%)|Niska wartość bazowa chroni<br>wypracowane schematy przed<br>zniszczeniem, jednocześnie<br>umożliwiając eksplorację przestrzeni<br>(w eksperymentach zbadano również<br>wariant 0,20).|



## **4. Wyniki eksperymentów** 

##### **Konfiguracja testów i badane warianty** 

Aby sprawdzić, jak dobór parametrów wpływa na skuteczność układania paczek w pojeździe, przeprowadzono trzy serie testów. Każdy wariant uruchomiono **10 razy** dla stałego zestawu 40 wygenerowanych paczek (o łącznej objętości 2287383 _c m_ 3 i wadze 706 _kg_ , co przekracza pojemność i ładowność pojazdu wynoszącą odpowiednio 2000000 _c m_ 3 oraz 500 _kg_ , dzięki czemu algorytm faktycznie musiał wybierać najlepsze paczki). W każdym uruchomieniu ewolucja trwała 500 pokoleń, a prawdopodobieństwo krzyżowania PMX oraz rozmiar turnieju pozostały bez zmian względem sekcji 3. 

Testowane warianty różniły się liczebnością populacji oraz szansą na mutację: 

- **Konfiguracja bazowa:** populationSize = 100, SwapMutator = 0.05. 

- **Wyższa mutacja:** populationSize = 100, SwapMutator = 0.20 - użycie wyższej mutacji polegało na zweryfikowaniu czy częstsze mieszanie paczek pomoże w lepszym ułożeniu towaru. 

- **Mniejsza populacja:** populationSize = 30, SwapMutator = 0.05 - sprawdzenie, jak bardzo spadnie jakość załadunku, gdy algorytm będzie miał mniej rozwiązań do wyboru w jednym pokoleniu. 

##### **Przebieg ewolucji i zbieżność algorytmu** 

Pierwszy wykres pokazuje uśredniony przebieg ewolucji z 10 uruchomień dla konfiguracji bazowej na przestrzeni 500 pokoleń. Na wykresie widać wyraźny podział na dwa etapy: 



<!-- Start of picture text -->
84 Przebieg ewolucji (zbliżenie na najlepszy i średni wynik)<br>82<br>80<br>78<br>76<br>Wypetnienie auta [%] Najlepszy osobnik<br>74 Średni w populacji (wygładzony)<br>Koniec fazy szybkiego wzrostu (~30 pokolenie)<br>72<br>Pełny rozrzut populacji (wraz z najgorszym osobnikiem)<br>80.0<br>77.5<br>75.0<br>72.5<br>70.0<br>67.5<br>65.0<br>Wypelnienie auta [%] Najlepszy osobnik<br>62.5 Średni w populacji (wygładzony)<br>60.0 Najgorszy w populacji (wygładzony)<br>100 200 300 400 500<br>Pokolenie<br><!-- End of picture text -->

**1. Faza szybkiego wzrostu** 

Na samym starcie (pokolenie 1) losowo ułożone paczki wypełniają średnio 75,28% przestrzeni ładunkowej (1505590 _c m_ 3) dla najlepszego osobnika oraz 68,91% średnio w 

całej populacji. Przez pierwsze 30 pokoleń selekcja turniejowa i krzyżowanie bardzo szybko odrzucają słabe kolejności załadunku, dzięki czemu wypełnienie paki gwałtownie rośnie do poziomu 79,45% (1588921 _c m_ 3). 

**2. Faza stabilizacji i powolnego dopracowywania (pokolenia 31–500):** 

Po 30. pokoleniu krzywa wyraźnie się wypłaszcza. Algorytm znalazł już dobry układ bazowy i od tego momentu tylko delikatnie go poprawia dzięki mutacji (zamianie pojedynczych paczek miejscami), dochodząc w 500. pokoleniu do średniego wyniku najlepszego osobnika na poziomie **80,40%** (1608018 _c m_ 3). 

Na dolnym panelu wykresu widać pełny rozrzut populacji wraz z najgorszym osobnikiem (czerwona linia), który oscyluje wokół 64–65% wypełnienia. Taki duży odstęp między najgorszym a najlepszym osobnikiem (ok. 15 punktów procentowych) jest zjawiskiem korzystnym – oznacza, że mutacja cały czas wprowadza do populacji nowe, odmienne układy paczek i algorytm nie utknął w jednym miejscu. 

**Drugi wykres** zestawia średnie wypełnienie pojazdu wraz z odchyleniem standardowym (z 10 prób) dla wszystkich trzech przetestowanych konfiguracji: 



<!-- Start of picture text -->
84 Porównanie wariantów algorytmu (średnia ± odchylenie std. z 10 prób)<br>83 80.77% 81.16%<br>(±1.19%) (±0.84%)<br>82<br>79.34%<br>(±1.43%)<br>81<br>80<br>79<br>78<br>Średnie wypelnienie auta [%]77<br>76<br>75<br>Konfiguracja bazowa Wyższa mutacja Mniejsza populacja<br>(Pop=100, Mut=0.05) (Pop=100, Mut=0.20) (Pop=30, Mut=0.05)<br><!-- End of picture text -->

|Wariant algorytmu|Średnie<br>wypełnienie [%]|Średnia objętość<br>[cm3]|Odchylenie<br>standardowe [%]|
|---|---|---|---|
|Konfiguracja bazowa (Pop=100,<br>Mut=0.05)|80,77%|1615429 cm3|±1,19% (23737 cm3)|
|Wyższa mutacja (Pop=100,||||
|Mut=0.20)|81,16%|1623231 cm3|±0,84% (16872 cm3)|
|Mniejsza populacja (Pop=30,||||
|Mut=0.05)|79,34%|1586798 cm3|±1,43% (28641 cm3)|



Zestawienie to prowadzi do dwóch konkretnych wniosków: 

**Zwiększenie mutacji do 20% poprawiło wyniki i ich powtarzalność:** Wariant z Mut = 0.20 uzyskał najwyższe średnie wypełnienie ( **81,16%** ) oraz najmniejsze odchylenie standardowe (± 0,84%). W problemie układania paczek w 3D kolejność ma duże znaczenie, a częstsze zamiany par paczek pomagają skuteczniej przełamywać blokady przestrzenne. 

**Zmniejszenie populacji do 30 osobników pogorszyło rezultat:** Przy małej populacji średnie wypełnienie spadło do **79,34%** , a rozrzut wyników między kolejnymi uruchomieniami wzrósł do ±1,43%. Mniejsza pula osobników daje zbyt małą różnorodność na starcie, przez co algorytm szybciej traci świeże kombinacje i częściej kończy na gorszym układzie. 

##### **Omówienie najlepszego znalezionego rozwiązania** 

Najlepsze rozwiązania uzyskane w trakcie eksperymentów pozwalają wypełnić nieco ponad **81% przestrzeni ładunkowej** pojazdu (ok. 1623000 _c m_ 3 z 2000000 _c m_ 3), przy zachowaniu wszystkich twardych ograniczeń: żadna paczka nie wystaje poza obrys auta, bryły nie nachodzą na siebie, a łączna masa załadunku nie przekracza dopuszczalnych 500 _kg_ . 

Warto zauważyć, że w trójwymiarowym pakowaniu różnorodnych prostopadłościanów o losowych wymiarach (od 20 _cm_ do ponad 60 _cm_ na krawędź) wynik powyżej 80% jest bardzo dobrym rezultatem. Pozostałe ~19% wolnej przestrzeni nie wynika z błędu algorytmu, lecz z fizycznych ograniczeń samego zestawu danych – po pierwsze łączna waga wszystkich 40 paczek wynosi 706 _kg_ (więc część paczek musi zostać odrzucona ze względu na limit 500 _kg_ ), a po drugie nieregularne wymiary pudełek zawsze generują drobne luki między paczkami oraz przy suficie i ścianach przestrzeni ładunkowej, w których nie zmieści się już żaden z pozostałych elementów. 

## **5. Podsumowanie** 

W ramach projektu z powodzeniem zaprojektowano i zaimplementowano algorytm ewolucyjny rozwiązujący trójwymiarowy problem pakowania (3D Bin Packing Problem) w języku Java z wykorzystaniem biblioteki Jenetics 7.2.0. Połączenie reprezentacji permutacyjnej kolejności załadunku, dedykowanych operatorów genetycznych (selekcja turniejowa, krzyżowanie PMX, mutacja SwapMutator) oraz deterministycznego dekodera przestrzennego Bottom-Left-Back pozwoliło skutecznie optymalizować wykorzystanie przestrzeni ładunkowej pojazdu kurierskiego z uwzględnieniem ograniczeń wymiarowych, kolizyjnych i wagowych. 

Przeprowadzone eksperymenty (po 10 niezależnych uruchomień dla każdej konfiguracji) potwierdziły wysoką skuteczność oraz wydajność przyjętego rozwiązania. Algorytm już w pierwszych 30 pokoleniach wyraźnie poprawiał losowe układy początkowe, a ostatecznie osiągał średnie wypełnienie na poziomie ponad 81% (dla wariantu z wyższą mutacją 0,20), zachowując bardzo krótki czas obliczeń poniżej jednej sekundy na pojedynczy przebieg. Badania dowiodły, że w tego typu problemach kombinatorycznych utrzymanie odpowiednio dużej populacji oraz wyższego prawdopodobieństwa mutacji kluczowo wpływa zarówno na jakość, jak i na powtarzalność znajdowanych rozwiązań. 

## **Bibliografia** : 

[1] Goldberg D.E., Algorytmy genetyczne i ich zastosowania, WNT, Warszawa 2003. [2] Michalewicz Z., Algorytmy genetyczne + struktury danych = programy ewolucyjne, WNT, Warszawa 1999. [3] Martello S., Pisinger D., Vigo D., The Three-Dimensional Bin Packing Problem, Operations Research, vol. 48, no. 2, 2000, pp. 256-267. 

