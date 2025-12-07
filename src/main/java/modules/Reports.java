
package modules;

import java.util.List;

/**
 *
 * @author CarlosErnesto
 */
public class Reports {
    private Inventory inventory;
    private Sales sales;

    public Reports(Inventory inventory, Sales sales) {
        this.inventory = inventory;
        this.sales = sales;
    }

    public void generateReport() {
        System.out.println("\n--- Generación de Reporte General ---");

        // Imprime en consola el inventario
        inventory.printInventory();

        // Imprime e historial de ventas
        System.out.println("\n--- Historial de Ventas ---");
        List<String> salesHistory = sales.getSalesHistory();
        if (salesHistory.isEmpty()) {
            System.out.println("No se han registrado ventas.");
        } else {
            for (String sale : salesHistory) {
                System.out.println(sale);
            }
        }
    }

}
