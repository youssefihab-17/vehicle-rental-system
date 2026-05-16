public class Truck extends Vehicle {
    //=====ATTRIBUTES(special for this class)====//
    private double loadCapacity;

    public Truck(String plateNumber, String model, double dailyRate, double loadCapacity) {


        super(plateNumber, model, dailyRate);
        this.loadCapacity = loadCapacity;
    }

    //=====MethodOverriding=====//

    @Override
    public double calculateRentalCost(int days) {
        double total = getDailyRate() * days;

// Apply a 200 EGP insurance charge if the truck's load capacity exceeds 5 tons
        if (loadCapacity > 5.0) {
            total += 200 * days;
        }
        return total;
    }


    @Override
    public void displayInfo() {
        System.out.println();
        super.displayInfo();
        System.out.println("Type: Truck | Load Capacity: " + loadCapacity + " Tons");
    }

}













