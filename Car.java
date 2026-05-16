//====1.INHERITANCE====//

public class Car extends Vehicle {
//=====ATTRIBUTES(special for this class)====//
    private String carType;
    private int intYear;

    //====CONSTRUCTOR====//


    public Car(String plateNumber, String model, double dailyRate, String carType, int intYear) {
        super(plateNumber, model, dailyRate);// Invokes the superclass constructor
        this.carType = carType;
        this.intYear = intYear;
    }

    //====MethodOverriding====//


    @Override
    public double calculateRentalCost(int days) {
        double total = getDailyRate() * days;

        // Apply a 10% premium if the car model is newer than 2023
        if (intYear > 2023) {
            total += total * 0.10;
        }

        // Apply a flat daily charge of 100 EGP if the car type is an SUV


        if (carType.equalsIgnoreCase("SUV")) {
            total += 100 * days;
        }
        return total;
    }



    @Override
    public void displayInfo() {

        super.displayInfo();
        System.out.println("Type: " + carType + " | Year: " + intYear);
    }
}

