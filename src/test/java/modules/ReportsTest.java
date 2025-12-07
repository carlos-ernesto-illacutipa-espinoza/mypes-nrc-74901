package modules;

import org.junit.Before;
import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.Assert.*;

public class ReportsTest {

    private Inventory inventory;
    private Sales sales;
    private Reports reports;
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @Before
    public void setUp() {
        inventory = new Inventory();
        sales = new Sales(inventory);
        reports = new Reports(inventory, sales);
        System.setOut(new PrintStream(outContent)); // Captura la salida de la consola
    }

    @Test
    public void testFullReport() {
        // Corresponde a CP-REP-01
        inventory.updateStock("Laptop", 10);
        inventory.updateStock("Mouse", 20);
        
        // Simulación de una venta (no podemos usar el método de input aquí, así que modificamos el estado directamente)
        inventory.updateStock("Laptop", 7); // 10 - 3 = 7
        sales.getSalesHistory().add("Producto: Laptop, Cantidad: 3");

        reports.generateReport();
        String output = outContent.toString();

        assertTrue(output.contains("--- Inventario Actual ---"));
        assertTrue(output.contains("Laptop: 7"));
        assertTrue(output.contains("Mouse: 20"));
        assertTrue(output.contains("--- Historial de Ventas ---"));
        assertTrue(output.contains("Producto: Laptop, Cantidad: 3"));
    }

    @Test
    public void testEmptyReport() {
        // Corresponde a CP-REP-02
        reports.generateReport();
        String output = outContent.toString();

        assertTrue(output.contains("El inventario está vacío."));
        assertTrue(output.contains("No se han registrado ventas."));
    }

    @Test
    public void testReportWithInventoryOnly() {
        // Corresponde a CP-REP-03
        inventory.updateStock("Teclado", 15);
        reports.generateReport();
        String output = outContent.toString();

        assertTrue(output.contains("Teclado: 15"));
        assertTrue(output.contains("No se han registrado ventas."));
    }

    @org.junit.After
    public void restoreStreams() {
        System.setOut(originalOut); // Restaura la salida original de la consola
    }
}
