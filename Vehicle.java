//===SUPERCLASS===//
//ABSTRACT CLASS
//INTERFACE
public abstract class Vehicle implements Rentable {
    //=====ATTRUBUTES=====//
    private String plateNumber;
    private String model;
    private double dailyRate;
    private boolean isAvailable;

    //=====CONSTRUCTOR=====//


    public Vehicle(String plateNumber, String model, double dailyRate) {
        this.plateNumber = plateNumber;
        this.model = model;
        this.dailyRate = dailyRate;
        this.isAvailable = true;// Sets the default availability when a vehicle enters the system

    }


 //===(rent)===//

    @Override
    public void rentItem() {


        if (!isAvailable) {
            System.out.println("Error: " + model + " is already rented. Cannot rent again.");
        } else {

            this.isAvailable = false;
            System.out.println("Item " + model + " has been rented successfully.");
        }
    }

    //====(return)====//

    @Override
    public void returnItem() {


        if (isAvailable) {
            System.out.println("Error: " + model + " is already available. Cannot return it again.");
        } else {

            this.isAvailable = true;
            System.out.println("Item " + model + " has been returned successfully.");
        }
    }

    //=====AbstractMethod=====//
    //to be overridden by subclasses for custom pricing logic
    public abstract double calculateRentalCost(int days);


    //=====GETTERS AND SETTERS=====//

    public String getPlateNumber() {
        return plateNumber;
    }

    public String getModel() {
        return model;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    //====DisplayMethod====//
    public void displayInfo() {

        String status;
        if (isAvailable) {
            status = "Available";
        } else {
            status = "Rented";
        }
        System.out.println("Plate: " + plateNumber + " | Model: " + model +
                " | Rate/Day: " + dailyRate + " EGP | Status: " + status);

    }
}
