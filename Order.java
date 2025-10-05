package javaproject;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private int id;
    private Customer customer;
    private List<OrderItem> items = new ArrayList<>();
    private String status = "Pending";

    public Order(int id, Customer customer) {
        this.id = id;
        this.customer = customer;
    }

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public double getTotalAmount() {
        double total = 0;
        for (OrderItem item : items) total += item.getSubtotal();
        return total;
    }

    public List<OrderItem> getItems() { return items; }
    public Customer getCustomer() { return customer; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public void confirmOrder() {
        for (OrderItem item : items) {
            item.getProduct().reduceStock(item.getQuantity());
        }
        status = "Confirmed";
    }

    @Override
    public String toString() {
        return "Order ID: " + id + "\nCustomer: " + customer + "\nStatus: " + status +
               "\nTotal: ₹" + getTotalAmount();
    }
}
