public class Main {
    public static void main(String[] args) {
        Car car = new Car("BMW", 2021, 4, "diesel");
        Motorcycle motorcycle = new Motorcycle("Honda", 2024, false);
        Truck truck = new Truck("Mercedes-Benz", 2019, 134.4, 3);
        Driver driver1 = new Driver("Alen", "0000001");
        Driver driver2 = new Driver("Vagiv", "0000002");
        car.setDriver(driver2);
        truck.setDriver(driver1);
        motorcycle.setDriver(driver1);
        Vehicle[] array = {car, motorcycle, truck};
        for (int i = 0; i < array.length; i++) {
            array[i].startEngine();
            array[i].displayInfo();
            array[i].stopEngine();
            array[i].showDriver();
            System.out.print("\n\n");
        }
    }
}