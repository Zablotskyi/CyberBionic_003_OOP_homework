public class Vehicle {
    private double x;
    private double y;
    private int price;
    private short speed;
    private short productionYear;

    public Vehicle(double x, double y, int price, short speed, short productionYear) {
        this.x = x;
        this.y = y;
        this.price = price;
        this.speed = speed;
        this.productionYear = productionYear;
    }

    public Vehicle() {
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public short getSpeed() {
        return speed;
    }

    public void setSpeed(short speed) {
        this.speed = speed;
    }

    public short getProductionYear() {
        return productionYear;
    }

    public void setProductionYear(short productionYear) {
        this.productionYear = productionYear;
    }

    public void showInfo() {
        System.out.println("Координати: (" + x + ", " + y + ")");
        System.out.println("Ціна: " + price);
        System.out.println("Швидкість: " + speed);
        System.out.println("Рік випуску: " + productionYear);
    }
}
