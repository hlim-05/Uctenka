
# Účtenka (Uctenka)

**Navrhovaná verze: 1.0.0**

## Popis projektu

Účtenka je jednoduchá konzolová aplikace vytvořená
v programovacím jazyce Java v rámci předmětu
Programování v Javě na VŠE.

Aplikace načítá seznam produktů a jejich ceny
z textového souboru, umožňuje uživateli zadávat
nakupované produkty a jejich množství a následně
vytváří účtenku v textovém souboru.

## Autoři

- Lukáš Uher
- Matyáš Hlinka
- Jan Švarc
- Matouš Fürst

## Použité technologie

- Java (JDK 25)
- JUnit 5.11.4
- Git
- GitHub
- IntelliJ IDEA

## Funkce aplikace

- Načítání produktů a cen ze souboru.
- Zobrazení nabídky produktů.
- Zadávání produktů a jejich množství.
- Kontrola existence produktu.
- Kontrola platnosti zadaného množství.
- Výpočet ceny nakoupených položek.
- Zápis účtenky do textového souboru.

## Struktura projektu

- `Uctenka/src/Main.java` - hlavní zdrojový kód.
- `Uctenka/test/MainTest.java` - automatické testy.
- `Uctenka/produkty.txt` - seznam produktů a cen.
- `Uctenka/uctenka.txt` - výstupní soubor s účtenkou.
- `README.md` - dokumentace projektu.

## Požadavky

Pro sestavení aplikace je potřeba mít nainstalovaný
JDK 25 a dostupné příkazy `java`, `javac` a `jar`.

## Stažení projektu

```bash
git clone https://github.com/hlim-05/Uctenka.git
cd Uctenka/Uctenka
```

## Sestavení aplikace

Zdrojový kód zkompilujeme pomocí příkazu:

```bash
javac -encoding UTF-8 -d build src/Main.java
```

Následně vytvoříme spustitelný JAR soubor:

```bash
jar --create --file Uctenka-1.0.0.jar --main-class Main -C build .
```

Při vytváření další verze aplikace upravíme číslo
verze v názvu JAR souboru a v dokumentaci
a znovu provedeme sestavení.

## Spuštění aplikace

```bash
java -jar Uctenka-1.0.0.jar
```

Aplikaci spouštíme ze složky, ve které se nachází
soubor `produkty.txt`. Ke spuštění není potřeba
IntelliJ IDEA.

## Formát vstupního souboru

Soubor `produkty.txt` obsahuje názvy produktů
a jejich jednotkové ceny v celých korunách.
Jednotlivé hodnoty jsou oddělené středníkem.

Příklad:

```text
voda;12
chleb;35
mleko;25
```

## Použití aplikace

1. Spusťte aplikaci.
2. Vyberte produkt ze zobrazené nabídky.
3. Zadejte požadované množství.
4. Pokračujte v nákupu nebo napište `konec`.
5. Otevřete vygenerovaný soubor `uctenka.txt`.

Soubor `uctenka.txt` se při novém nákupu přepisuje.

## Unit testy

Automatické testy jsou vytvořeny pomocí knihovny
JUnit 5 a nacházejí se ve třídě `MainTest`.

Testy ověřují:

- Výpočet ceny produktu (3 testy).
- Kontrolu platnosti množství (4 testy).
- Vyhledávání produktů (4 testy).
- Načítání produktů ze souboru (3 testy).

Celkem bylo vytvořeno 14 unit testů.
Při posledním testování všechny úspěšně prošly.

### Spuštění testů

V IntelliJ IDEA otevřete soubor `MainTest.java`
a spusťte celou testovací třídu pomocí
možnosti Run 'MainTest'.

Pokud knihovna JUnit není dostupná, přidejte
do projektu knihovnu z Maven repozitáře:

`org.junit.jupiter:junit-jupiter:5.11.4`

Povolte tranzitivní závislosti a nastavte rozsah
knihovny na Test. Složku `Uctenka/test` označte
jako Test Sources Root.
