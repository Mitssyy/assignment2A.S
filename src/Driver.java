public class Driver {
    private String name;
    private String licenseNumber;
    public Driver(String name, String licenseNumber) {
        this.name =name;
        this.licenseNumber = licenseNumber;
    }
    public void displayDriverInfo() {
        System.out.println("Owner: " + name);
        System.out.println("license Number: " + licenseNumber);
    }
}

