public class Plane extends Vehicle {
    private short height;
    private short countOfPassengers;

    public Plane(double x, double y, int price, short speed, short productionYear, short height) {
        super(x, y, price, speed, productionYear);
        this.height = height;
        this.countOfPassengers = countOfPassengers;
    }

    public short getHeight() {
        return height;
    }

    public void setHeight(short height) {
        this.height = height;
    }

    public short getCountOfPassengers() {
        return countOfPassengers;
    }

    public void setCountOfPassengers(short countOfPassengers) {
        this.countOfPassengers = countOfPassengers;
    }

    @Override
    public void showInfo() {
        System.out.println("=== Літак (Plane) ===");
        super.showInfo();
        System.out.println("Висота: " + height);
        System.out.println("Кількість пасажирів: " + countOfPassengers);
    }
}
