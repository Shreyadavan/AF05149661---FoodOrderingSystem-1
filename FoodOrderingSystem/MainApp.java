package FoodOrderingSystem;
import java.util.Scanner;
public class MainApp {
	public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        MenuDAO menu = new MenuDAO();
        OrderDAO order = new OrderDAO();

        while(true) {
            System.out.println("\n1. Add Menu Item");
            System.out.println("2. View Menu");
            System.out.println("3. Update Menu Item");
            System.out.println("4. Delete Menu Item");
            System.out.println("5. Place Order");
            System.out.println("6. View Bill");
            System.out.println("7. Update Order");
            System.out.println("8. Delete Order");
            System.out.println("9. Exit");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.next();
                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();
                    menu.addItem(name, price);
                    break;

                case 2:
                    menu.viewMenu();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    System.out.print("New Price: ");
                    double newPrice = sc.nextDouble();
                    menu.updateItem(id, newPrice);
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    menu.deleteItem(sc.nextInt());
                    break;

                case 5:
                    System.out.print("Enter Item ID: ");
                    int itemId = sc.nextInt();
                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();
                    order.placeOrder(itemId, qty);
                    break;

                case 6:
                    order.generateBill();
                    break;

                case 7:
                    System.out.print("Order ID: ");
                    int oid = sc.nextInt();
                    System.out.print("New Quantity: ");
                    int q = sc.nextInt();
                    order.updateOrder(oid, q);
                    break;

                case 8:
                    System.out.print("Order ID: ");
                    order.deleteOrder(sc.nextInt());
                    break;

                case 9:
                    System.exit(0);
            }
        }
    }

}
