 class Cars {
    String owner;
    int brandNum;
    int serialNum;
    double fuel;

    Cars(String owner, int brandNum, int serialNum, double fuel) {
        this.owner = owner;
        this.brandNum = brandNum;
        this.serialNum = serialNum;
        this.fuel = fuel;

    }

    void start() {
        IO.println("Starting Car");
    }

    void stop() {
        IO.println("Stopping Car");
    }

    void checkFuel(double fuel) {
        IO.println("Checking Fuel" + fuel);
    }

    void display() {
        IO.println("Owner:" + owner);
        IO.println("Brand:" + brandNum);
        IO.println("Serial:" + serialNum);
        IO.println("Fuel:" + fuel + "liters");
    }
}
public class Car {
    void main() {
        Cars car = new Cars("rahim", 0, 1, 40);
        car.display();
        car.start();
        car.stop();
        car.checkFuel(15);
    }
}


