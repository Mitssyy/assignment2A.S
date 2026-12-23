public abstract class Vehicle {
    protected String brand;
    protected int year;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("year: " + year);
    }

    private Driver driver;

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public void showDriver() {
        if (driver != null) {
            driver.displayDriverInfo();
        } else {
            System.out.println("Error");
        }
    }
}
