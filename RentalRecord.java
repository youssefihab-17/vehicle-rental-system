public class RentalRecord {
    //====ATTRIBUTES====//
    private String customerName;
    private String vehicleModel;
    private double totalCost;

    //=====CONSTRUCTOR=====//
    public RentalRecord(String customerName, String vehicleModel, double totalCost) {
        this.customerName = customerName;
        this.vehicleModel = vehicleModel;
        this.totalCost = totalCost;
    }

    // A method to print the receipt details
    public void printReceipt() {
        System.out.println();
        System.out.println("--- Rental Receipt ---");
        System.out.println("Customer: " + customerName);
        System.out.println("Vehicle: " + vehicleModel);
        System.out.println("Total Cost: " + totalCost + " EGP");
    }



}
