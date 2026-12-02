import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main{
    public static int vypocitejCenu(int pocet, int cenaZaKus) {
        return pocet * cenaZaKus;
    }
    public static boolean jePlatneMnozstvi(int pocet) {
        return pocet > 0;
    }
    public static int najdiProdukt(ArrayList<String> produkty, String produkt) {
        return produkty.indexOf(produkt);
    }
    public static void nactiProdukty(String soubor,
                                     ArrayList<String> produkty,
                                     ArrayList<Integer> ceny) throws IOException {

        try (BufferedReader reader = new BufferedReader(new FileReader(soubor))) {
            String radek;

            while ((radek = reader.readLine()) != null) {
                String[] data = radek.split(";");
                produkty.add(data[0]);
                ceny.add(Integer.parseInt(data[1]));
            }
        }
    }
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        ArrayList<String> produkty = new ArrayList<>();
        ArrayList<Integer> ceny = new ArrayList<>();

        // Načtení produktů ze souboru
        try {
            nactiProdukty("produkty.txt", produkty, ceny);
        } catch (IOException e) {
            System.out.println("Chyba při čtení souboru");
        }

        //úvodní zpráva a výpis možných produktů
        System.out.println("Vítejte v obchodě!");
        System.out.println("Dnešní produkty: ");
        for (int i = 0; i < produkty.size(); i++) {
            System.out.println(produkty.get(i) + " - " + ceny.get(i) + " Kč");
        }

        String produkt;
        int pocet;
        int index;

        //smyčka opakující se dokud zákazník nakupuje, to co nakoupí se zapíše do souboru uctenka, ten je potreba vytvorit a jeste pred tim zapsat do nej hlavicku uctenky
        try{
            BufferedWriter writer = new BufferedWriter(new FileWriter("uctenka.txt"));
            while(true){
                System.out.println("Zadejte jméno produktu: ");
                produkt = scanner.nextLine().trim().toLowerCase();
                index = najdiProdukt(produkty, produkt);
                if (index == -1) {
                    System.out.println("Neznámý produkt");
                    break;
                }

                System.out.println("Zadejte množství produktu: ");
                try{
                    pocet = Integer.parseInt(scanner.nextLine());
                    if (!jePlatneMnozstvi(pocet)) {
                        System.out.println("Neznámé množství");
                        break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Neznámé množství");
                    break;
                }

                writer.write(produkt + " - " + pocet + "x" + ceny.get(index) + " - " + vypocitejCenu(pocet, ceny.get(index)) + " Kč");
                writer.newLine();

                System.out.println("Pro dokončení nákupu napište konec / Pro pokračování v nákupu stiskněte jinou klávesu");
                if (scanner.nextLine().equals("konec")){
                    break;
                }
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Chyba při zápisu do souboru");
        }
    }
}