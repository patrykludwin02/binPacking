import matplotlib.pyplot as plt
import pandas as pd

df = pd.read_csv('zbieznosc.csv', sep=';', decimal=',')

wariant = [
    "Konfiguracja bazowa\n(Pop=100, Mut=0.05)",
    "Wyższa mutacja\n(Pop=100, Mut=0.20)",
    "Mniejsza populacja\n(Pop=30, Mut=0.05)"
]

srednie_pct = [1615429 / 20000, 1623231 / 20000, 1586798 / 20000]
odchylenia_pct = [23736.50 / 20000, 16871.51 / 20000, 28640.99 / 20000]

plt.figure(figsize=(8.5,5), dpi=150)

slupki = plt.bar(
    wariant,
    srednie_pct,
    yerr=odchylenia_pct,
    capsize=8,
    color=["#1a3c74", "#0f7226", "#d80209"],
    width=0.5,
    edgecolor="black",
    alpha=0.9
)

plt.ylim(75, 84)
plt.ylabel("Średnie wypełnienie auta [%]")
plt.title("Porównanie wariantów algorytmu (średnia ± odchylenie std. z 10 prób)")
plt.grid(axis="y", linestyle="--", alpha=0.5)

for słupek, sr, odch in zip(slupki, srednie_pct, odchylenia_pct):
    plt.text(
        słupek.get_x() + słupek.get_width() / 2,
        sr + odch + 0.25,
        f"{sr:.2f}%\n(±{odch:.2f}%)",
        ha="center",
        va="bottom",
        fontsize=9.5,
        fontweight="bold"
    )

plt.tight_layout()
plt.savefig("wykres2_porownanie.png")
plt.show()