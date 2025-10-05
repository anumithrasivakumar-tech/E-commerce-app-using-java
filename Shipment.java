package javaproject;

public class Shipment {
    private Order order;
    private String status = "Not Shipped";

    public Shipment(Order order) { this.order = order; }

    public void shipOrder() {
        if (!order.getStatus().equals("Paid")) {
            System.out.println("Cannot ship. Payment not completed!");
            return;
        }
        status = "Shipped";
        order.setStatus("Shipped");
        System.out.println("Order Shipped Successfully!");
    }

    public String getStatus() { return status; }
}
