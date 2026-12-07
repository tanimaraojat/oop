
class Restaurant {

    double foodPrice;

    Restaurant(double foodPrice) {
        this.foodPrice = foodPrice;
    }

    double calculateTotalBill() {
        return foodPrice + (foodPrice * 0.10);
    }

    void estimateDeliveryTime() {
        IO.println("Delivery time: 40 minutes");
    }
}
class FastFoodRestaurant extends Restaurant {
    FastFoodRestaurant(double foodPrice) {
        super(foodPrice);
    }
    @Override
    double calculateTotalBill() {
        return foodPrice + (foodPrice * 0.15);
    }
    @Override
    void estimateDeliveryTime() {
        IO.println("Delivery time: 20 minutes");
    }
}

class FineDiningRestaurant extends Restaurant {

    FineDiningRestaurant(double foodPrice) {
        super(foodPrice);
    }

    @Override
    void estimateDeliveryTime() {
        IO.println("Delivery time: 60 minutes");
    }
}

public class p8 {

    public static void main(String[] args) {

        Restaurant r1 = new Restaurant(1000);
        FastFoodRestaurant r2 = new FastFoodRestaurant(1000);
        FineDiningRestaurant r3 = new FineDiningRestaurant(1000);
        IO.println("General Restaurant");
        IO.println("Total Bill: " + r1.calculateTotalBill());
        r1.estimateDeliveryTime();
        IO.println("\nFast Food Restaurant");
        IO.println("Total Bill: " + r2.calculateTotalBill());
        r2.estimateDeliveryTime();
        IO.println("\nFine Dining Restaurant");
        IO.println("Total Bill: " + r3.calculateTotalBill());
        r3.estimateDeliveryTime();
    }
}
