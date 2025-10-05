package javaproject;

public class Payment {
    private Order order;
    private double amount;
    private String status = "Unpaid";

    public Payment(Order order) {
        this.order = order;
        this.amount = order.getTotalAmount();
    }

    public void makePayment() {
        status = "Paid";
        order.setStatus("Paid");
        System.out.println("Payment Successful. Amount: ₹" + amount);
    }

    public String getStatus() { return status; }
}
