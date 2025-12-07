package modules;

import org.junit.Before;
import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.Assert.*;

public class InventoryTest {

    private Inventory inventory;
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @Before
    public void setUp() {
        inventory = new Inventory();
        System.setOut(new PrintStream(outContent)); // Captura la salida de la consola
    }

    @Test
    public void testAddProductAndGetStock() {
        // Corresponde a CP-INV-01
        inventory.updateStock("Laptop", 10);
        assertEquals(10, inventory.getStock("Laptop"));
    }

    @Test
    public void testUpdateExistingProduct() {
        // Corresponde a CP-INV-03
        inventory.updateStock("Laptop", 10);
        inventory.updateStock("Laptop", 5); // Actualiza la cantidad
        assertEquals(5, inventory.getStock("Laptop"));
    }
    
    @Test
    public void testGetStockForNonExistentProduct() {
        assertEquals(0, inventory.getStock("Silla"));
    }

    @Test
    public void testPrintInventory() {
        // Corresponde a CP-INV-02
        inventory.updateStock("Laptop", 10);
        inventory.updateStock("Mouse", 25);
        inventory.printInventory();
        String expectedOutput = "Laptop: 10";
        String expectedOutput2 = "Mouse: 25";
        assertTrue(outContent.toString().contains(expectedOutput));
        assertTrue(outContent.toString().contains(expectedOutput2));
    }

    @Test
    public void testPrintEmptyInventory() {
        // Corresponde a CP-INV-04
        inventory.printInventory();
        String expectedOutput = "El inventario está vacío.";
        assertTrue(outContent.toString().contains(expectedOutput));
    }

    @org.junit.After
    public void restoreStreams() {
        System.setOut(originalOut); // Restaura la salida original de la consola
    }
}
