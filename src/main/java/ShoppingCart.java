public class ShoppingCart {

    private double totalPrice;

    public ShoppingCart() {
        this.totalPrice = 0;
    }

    public void addProduct(double price) {
        totalPrice = totalPrice + price;
    }

    public void removeProduct(double price) {
        if (price > totalPrice) {
            totalPrice = 0;
        } else {
            totalPrice = totalPrice - price;
        }
    }

    public double getTotal() {
        return totalPrice;
    }


}


