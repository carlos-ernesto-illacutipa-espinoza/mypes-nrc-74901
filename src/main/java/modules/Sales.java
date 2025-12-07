package modules;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author CarlosErnesto
 */
public class Sales {
    private Inventory inventory;
    private List<String> salesHistory;

    public Sales(Inventory inventory) {
        this.inventory = inventory;
        this.salesHistory = new ArrayList<>();
    }

    public List<String> getSalesHistory() {
        return salesHistory;
    }

    public void registerSale() {
        Scanner scanner = new Scanner(System.in);
        int quantity = 0;

        System.out.println("\n--- Registro de Venta ---");
        System.out.print("Ingrese el nombre del producto: ");
        String productName = scanner.nextLine();

        try {
            System.out.print("Ingrese la cantidad vendida: ");
            quantity = Integer.parseInt(scanner.nextLine());
            if (quantity <= 0) {
                System.out.println("Error: La cantidad debe ser un número positivo.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un número válido para la cantidad.");
            return;
        }

        int currentStock = inventory.getStock(productName);

        if (currentStock == 0) {
            System.out.println("Error: El producto '" + productName + "' no existe en el inventario.");
            return;
        }

        if (currentStock < quantity) {
            System.out.println("Error: Stock insuficiente. Stock actual: " + currentStock);
            return;
        }

        inventory.updateStock(productName, currentStock - quantity);
        String saleRecord = "Producto: " + productName + ", Cantidad: " + quantity;
        salesHistory.add(saleRecord);
        System.out.println("Venta registrada correctamente.");
    }

}
