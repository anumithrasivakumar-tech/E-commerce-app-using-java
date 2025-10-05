package javaproject;

import java.util.*;

public class ECommerceSystem {
    private static Scanner sc = new Scanner(System.in);
    private static List<Product> products = new ArrayList<>();
    private static List<Customer> customers = new ArrayList<>();
    private static List<Order> orders = new ArrayList<>();

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== E-Commerce Management ===");
            System.out.println("1. Add Product");
            System.out.println("2. Add Customer");
            System.out.println("3. Place Order");
            System.out.println("4. Make Payment");
            System.out.println("5. Ship Order");
            System.out.println("6. Request Return");
            System.out.println("7. Display Products");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addProduct();
                case 2 -> addCustomer();
                case 3 -> placeOrder();
                case 4 -> makePayment();
                case 5 -> shipOrder();
                case 6 -> requestReturn();
                case 7 -> displayProducts();
                case 8 -> System.out.println("Exiting System...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 8);
    }

    private static void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Price: ");
        double price = sc.nextDouble();
        System.out.print("Enter Stock: ");
        int stock = sc.nextInt();
        products.add(new Product(id, name, price, stock));
        System.out.println("Product Added Successfully!");
    }

    private static void addCustomer() {
        System.out.print("Enter Customer ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        customers.add(new Customer(id, name, email));
        System.out.println("Customer Added Successfully!");
    }

    private static void placeOrder() {
        System.out.print("Enter Customer ID: ");
        int cid = sc.nextInt();
        Customer customer = customers.stream()
                .filter(c -> c.getId() == cid)
                .findFirst()
                .orElse(null);
        if (customer == null) {
            System.out.println("Customer not found!");
            return;
        }

        Order order = new Order(orders.size() + 1, customer);
        while (true) {
            displayProducts();
            System.out.print("Enter Product ID (0 to finish): ");
            int pid = sc.nextInt();
            if (pid == 0) break;

            Product product = products.stream()
                    .filter(p -> p.getId() == pid)
                    .findFirst()
                    .orElse(null);
            if (product == null) {
                System.out.println("Invalid Product!");
                continue;
            }

            System.out.print("Enter Quantity: ");
            int qty = sc.nextInt();
            if (qty > product.getStock()) {
                System.out.println("Insufficient Stock!");
                continue;
            }
            order.addItem(new OrderItem(product, qty));
        }

        order.confirmOrder();
        orders.add(order);
        System.out.println("Order Confirmed! Invoice Total: ₹" + order.getTotalAmount());
    }

    private static void makePayment() {
        System.out.print("Enter Order ID: ");
        int id = sc.nextInt();
        Order order = getOrderById(id);
        if (order == null) return;

        Payment payment = new Payment(order);
        payment.makePayment();
    }

    private static void shipOrder() {
        System.out.print("Enter Order ID: ");
        int id = sc.nextInt();
        Order order = getOrderById(id);
        if (order == null) return;

        Shipment shipment = new Shipment(order);
        shipment.shipOrder();
    }

    private static void requestReturn() {
        System.out.print("Enter Order ID: ");
        int id = sc.nextInt();
        Order order = getOrderById(id);
        if (order == null) return;

        System.out.print("Enter Product ID to Return: ");
        int pid = sc.nextInt();
        Product product = products.stream().filter(p -> p.getId() == pid).findFirst().orElse(null);
        if (product == null) {
            System.out.println("Product not found!");
            return;
        }

        System.out.print("Enter Quantity to Return: ");
        int qty = sc.nextInt();

        ReturnRequest rr = new ReturnRequest(order, product, qty);
        rr.processReturn();
    }

    private static void displayProducts() {
        System.out.println("\nAvailable Products:");
        for (Product p : products) System.out.println(p);
    }

    private static Order getOrderById(int id) {
        for (Order o : orders) {
            if (o.toString().contains("Order ID: " + id)) return o;
        }
        System.out.println("Order not found!");
        return null;
    }
}

