from pathlib import Path
import pandas as pd
import matplotlib.pyplot as plt

folder = Path(__file__).parent
df = pd.read_csv(folder / "zbieznosc.csv", sep=";", decimal=",")

# Przeliczenie cm3 na procent wypełnienia paki (2 000 000 cm3 = 100%)
MAX_OBJETOSC = 2_000_000.0
best_pct = (df["Najlepszy_Fitness"] / MAX_OBJETOSC) * 100
mean_pct = (df["Sredni_Fitness"] / MAX_OBJETOSC) * 100
worst_pct = (df["Najgorszy_Fitness"] / MAX_OBJETOSC) * 100

# Wygładzenie poszarpanych linii (średnia z 10 pokoleń)
mean_smooth = mean_pct.rolling(10, min_periods=1).mean()
worst_smooth = worst_pct.rolling(10, min_periods=1).mean()

# Dwa wykresy jeden pod drugim
fig, (ax1, ax2) = plt.subplots(2, 1, figsize=(10, 7), dpi=150, sharex=True)

# Górny wykres: zbliżenie na najlepszego i średniego
ax1.plot(df["Pokolenie"], best_pct, label="Najlepszy osobnik", color="#1f77b4", linewidth=2)
ax1.plot(df["Pokolenie"], mean_smooth, label="Średni w populacji (wygładzony)", color="#2ca02c", linewidth=1.8)
ax1.axvline(x=30, color="gray", linestyle=":", label="Koniec fazy szybkiego wzrostu (~30 pokolenie)")
ax1.set_ylim(72, 84)
ax1.set_ylabel("Wypełnienie auta [%]")
ax1.set_title("Przebieg ewolucji (zbliżenie na najlepszy i średni wynik)")
ax1.grid(True, linestyle="--", alpha=0.5)
ax1.legend(loc="lower right")

# Dolny wykres: wszystkie trzy linie (wraz z najgorszym)
ax2.plot(df["Pokolenie"], best_pct, label="Najlepszy osobnik", color="#1f77b4", linewidth=2)
ax2.plot(df["Pokolenie"], mean_smooth, label="Średni w populacji (wygładzony)", color="#2ca02c", linewidth=1.8)
ax2.plot(df["Pokolenie"], worst_smooth, label="Najgorszy w populacji (wygładzony)", color="#d62728", linewidth=1.5)
ax2.set_xlabel("Pokolenie")
ax2.set_ylabel("Wypełnienie auta [%]")
ax2.set_title("Pełny rozrzut populacji (wraz z najgorszym osobnikiem)")
ax2.grid(True, linestyle="--", alpha=0.5)
ax2.legend(loc="lower right")

plt.tight_layout()
plt.savefig(folder / "wykres1_zbieznosc.png")
plt.show()