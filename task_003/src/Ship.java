public class Ship extends Vehicle {
    private short countOfPassengers;
    private String homePort;

    public Ship(double x, double y, int price, short speed, short productionYear, short countOfPassengers, String homePort) {
        super(x, y, price, speed, productionYear);
        this.countOfPassengers = countOfPassengers;
        this.homePort = homePort;
    }

    @Override
    public void showInfo() {
        System.out.println("=== Корабель (Ship) ===");
        super.showInfo();
        System.out.println("Кількість пасажирів: " + countOfPassengers);
        System.out.println("Порт приписки: " + homePort);
    }
}
