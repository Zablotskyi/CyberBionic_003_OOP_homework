public class Car extends Vehicle {
    public Car() {
    }

    public Car(double x, double y, double price, double speed, int year) {
        super(x, y, (int) price, (short) speed, (short) year);
    }
    @Override
    public void showInfo() {
        System.out.println("=== Авто (Car) ===");
        super.showInfo();
    }
}
