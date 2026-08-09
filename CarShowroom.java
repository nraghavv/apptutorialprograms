class Car {

    String model;
    int price;

    Car() {
        model = "Not Entered";
        price = 0;
    }

    Car(String m) {
        model = m;
        price = 0;
    }

    Car(String m, int p) {
        model = m;
        price = p;
    }
    void display() {
        System.out.println("Model : " + model);
        System.out.println("Price : " + price);
        System.out.println();
    }
}

public class CarShowroom {
    public static void main(String[] args) {

        Car c1 = new Car();
        Car c2 = new Car("Maruti Suzuki Swift");
        Car c3 = new Car("Porsche", 1800000);

        c1.display();
        c2.display();
        c3.display();
    }
}