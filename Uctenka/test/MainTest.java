
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.io.TempDir;

public class MainTest {

    @Test
    void testVypocetCeny() {
        assertEquals(60, Main.vypocitejCenu(3, 20));
    }

    @Test
    void testCenaJednohoProduktu() {
        assertEquals(50, Main.vypocitejCenu(1, 50));
    }

    @Test
    void testNulovaCenaProduktu() {
        assertEquals(0, Main.vypocitejCenu(5, 0));
    }
    @Test
    void testPlatneMnozstvi() {
        assertTrue(Main.jePlatneMnozstvi(5));
    }

    @Test
    void testMinimalniMnozstvi() {
        assertTrue(Main.jePlatneMnozstvi(1));
    }

    @Test
    void testNuloveMnozstvi() {
        assertFalse(Main.jePlatneMnozstvi(0));
    }

    @Test
    void testZaporneMnozstvi() {
        assertFalse(Main.jePlatneMnozstvi(-3));
    }
    @Test
    void testPrvniProdukt() {
        ArrayList<String> produkty = new ArrayList<>(
                List.of("chleb", "mleko", "maslo"));

        assertEquals(0, Main.najdiProdukt(produkty, "chleb"));
    }

    @Test
    void testExistujiciProdukt() {
        ArrayList<String> produkty = new ArrayList<>(
                List.of("chleb", "mleko", "maslo"));

        assertEquals(1, Main.najdiProdukt(produkty, "mleko"));
    }

    @Test
    void testNeexistujiciProdukt() {
        ArrayList<String> produkty = new ArrayList<>(
                List.of("chleb", "mleko", "maslo"));

        assertEquals(-1, Main.najdiProdukt(produkty, "banan"));
    }

    @Test
    void testPrazdnySeznamProduktu() {
        ArrayList<String> produkty = new ArrayList<>();

        assertEquals(-1, Main.najdiProdukt(produkty, "chleb"));
    }
    @Test
    void testNacteniProduktu(@TempDir Path tempDir) throws IOException {
        Path soubor = tempDir.resolve("produkty.txt");
        Files.writeString(soubor, "chleb;35\nmleko;25\n");

        ArrayList<String> produkty = new ArrayList<>();
        ArrayList<Integer> ceny = new ArrayList<>();

        Main.nactiProdukty(soubor.toString(), produkty, ceny);

        assertEquals(List.of("chleb", "mleko"), produkty);
        assertEquals(List.of(35, 25), ceny);
    }

    @Test
    void testPrazdnySoubor(@TempDir Path tempDir) throws IOException {
        Path soubor = tempDir.resolve("produkty.txt");
        Files.createFile(soubor);

        ArrayList<String> produkty = new ArrayList<>();
        ArrayList<Integer> ceny = new ArrayList<>();

        Main.nactiProdukty(soubor.toString(), produkty, ceny);

        assertTrue(produkty.isEmpty());
        assertTrue(ceny.isEmpty());
    }

    @Test
    void testNeexistujiciSoubor(@TempDir Path tempDir) {
        Path soubor = tempDir.resolve("neexistujici.txt");

        assertThrows(IOException.class, () ->
                Main.nactiProdukty(soubor.toString(),
                        new ArrayList<>(), new ArrayList<>()));
    }
}

