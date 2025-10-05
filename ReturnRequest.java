package javaproject;

public class ReturnRequest {
    private Order order;
    private Product product;
    private int quantity;
    public ReturnRequest(Order order, Product product, int quantity) {
        this.order = order;
        this.product = product;
        this.quantity = quantity;
    }

    public void processReturn() {
        boolean eligible = order.getStatus().equals("Shipped") && quantity > 0;
        if (eligible) {
            product.increaseStock(quantity);
            System.out.println("Return Approved. Stock Updated.");
        } else {
            System.out.println("Return Rejected.");
        }
    }
}
