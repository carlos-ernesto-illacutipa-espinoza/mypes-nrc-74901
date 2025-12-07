package modules;

import org.junit.Before;
import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import static org.junit.Assert.*;

public class SalesTest {

    private Inventory inventory;
    private Sales sales;
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private final InputStream originalIn = System.in;

    @Before
    public void setUp() {
        inventory = new Inventory();
        sales = new Sales(inventory);
        System.setOut(new PrintStream(outContent)); // Captura la salida de la consola
    }

    private void provideInput(String data) {
        ByteArrayInputStream testIn = new ByteArrayInputStream(data.getBytes());
        System.setIn(testIn);
    }

    @Test
    public void testSuccessfulSale() {
        // Corresponde a CP-VEN-01
        inventory.updateStock("Laptop", 10);
        String input = "Laptop\n3\n"; // Nombre del producto y cantidad
        provideInput(input);
        
        sales.registerSale();

        assertEquals(7, inventory.getStock("Laptop"));
        assertTrue(outContent.toString().contains("Venta registrada correctamente."));
        assertEquals(1, sales.getSalesHistory().size());
        assertTrue(sales.getSalesHistory().get(0).contains("Producto: Laptop, Cantidad: 3"));
    }

    @Test
    public void testSaleOfNonExistentProduct() {
        // Corresponde a CP-VEN-02
        String input = "Silla\n1\n";
        provideInput(input);
        sales.registerSale();
        assertTrue(outContent.toString().contains("Error: El producto 'Silla' no existe en el inventario."));
    }

    @Test
    public void testSaleWithInsufficientStock() {
        // Corresponde a CP-VEN-03
        inventory.updateStock("Laptop", 2);
        String input = "Laptop\n5\n";
        provideInput(input);
        sales.registerSale();
        assertTrue(outContent.toString().contains("Error: Stock insuficiente. Stock actual: 2"));
        assertEquals(2, inventory.getStock("Laptop")); // El stock no debe cambiar
    }
    
    @Test
    public void testSaleWithNegativeQuantity() {
        // Corresponde a CP-VEN-04
        inventory.updateStock("Laptop", 10);
        String input = "Laptop\n-2\n";
        provideInput(input);
        sales.registerSale();
        assertTrue(outContent.toString().contains("Error: La cantidad debe ser un número positivo."));
    }

    @Test
    public void testSaleWithNonNumericQuantity() {
        // Corresponde a CP-VEN-06
        inventory.updateStock("Laptop", 10);
        String input = "Laptop\nabc\n";
        provideInput(input);
        sales.registerSale();
        assertTrue(outContent.toString().contains("Error: Debe ingresar un número válido para la cantidad."));
    }

    @Test
    public void testSellEntireStock() {
        // Corresponde a CP-VEN-07
        inventory.updateStock("Laptop", 5);
        String input = "Laptop\n5\n";
        provideInput(input);
        sales.registerSale();
        assertEquals(0, inventory.getStock("Laptop"));
        assertTrue(outContent.toString().contains("Venta registrada correctamente."));
    }

    @org.junit.After
    public void restoreStreams() {
        System.setOut(originalOut);
        System.setIn(originalIn);
    }
}
