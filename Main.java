//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner user = new Scanner(System.in);

        //=====TotalCost====//
        double totalRentalCost = 0.0;

        //=====ArrayList=====//  //-------->(create el objet bta3 el arrayList)
        ArrayList<Car> cars = new ArrayList<>();
        ArrayList<Truck> trucks = new ArrayList<>();
        ArrayList<RentalRecord> rentalRecords = new ArrayList<>();

//====CarsInverntory====//   //------->(el data bta3et kol objet)
        cars.add(new Car("A123", "Toyota", 600, "Sedan", 2021));
        cars.add(new Car("B456", "Jeep", 900, "Suv", 2025));

//====TruckInverntory====//
        trucks.add(new Truck("C789", "Ford", 1200, 8.0));
        trucks.add(new Truck("D011", "Chevrolet", 800, 3.0));


//=====CustomerRegistration=====//
        String name = "";
        String phoneNumber = "";
        Customer currentCustomer = new Customer(name, phoneNumber);//------>(create object mn class customer)
        System.out.println("--- Welcome to Vehicle Rental System ---");

// Input validation loop to prompt user until valid credentials are provided
        boolean isRegistered = false;
        while (!isRegistered) { //----->(LOOP OPENED)
            System.out.print("Enter your name: ");
            name = user.nextLine();//----->(scanner usage)
            System.out.print("Enter your phone number: ");
            phoneNumber = user.nextLine();


            isRegistered = currentCustomer.register(name, phoneNumber);//---> 1.hynafez awel method f class customer
        } //------>(LOOP CLOSED)

//====SpecialNote====//
        System.out.print("Do you want to add a special note? (yes/no): ");
        String choice = user.nextLine();


        if (choice.equalsIgnoreCase("yes")) {
            System.out.print("Enter your special note: ");
            String note = user.nextLine();

            currentCustomer.register(name, phoneNumber, note);

        }

//====MainMenu(Loop)====//

        boolean running = true;
        while (running) { //----->(LOOP OPENED)
            System.out.println("--- Main Menu ---");
            System.out.println("1. Rent a Vehicle");
            System.out.println("2. Return a Vehicle");
            System.out.println("3. Quit");
            System.out.print("Choose an option: ");
            int option = user.nextInt();
            user.nextLine(); // Clear scanner buffer after reading integer


//1.(RENT)//


            switch (option) {
                case 1:
                    System.out.println("Select Category: 1. Car | 2. Truck");
                    int category = user.nextInt();
                    user.nextLine(); // Clear buffer

                    if (category == 1) {
                        System.out.println("Available Cars:");
                        System.out.println("Note:A 10% On Total Will Be Applied To Cars Newer Than The 2023 Model");
                        System.out.println("Note:A Daily 100 EGP Will Be Applied To Cars With SUV Type");
                        System.out.println();
                        int count = 1;//----> (regular counter)
                        //-----> (enhanced for loop)
                        for (Car c : cars) {
                            System.out.print(count++ + ". ");
                            c.displayInfo();
                        }
                        System.out.print("Enter The Number Of The Car You Want To rent: ");
                        int index = user.nextInt() - 1; // Adjust for 0-indexed ArrayList
                        user.nextLine(); // Clear buffer

                        if (index >= 0 && index < cars.size()) {
                            Car selectedCar = cars.get(index);

                            if (selectedCar.isAvailable()) {
                                System.out.print("Enter number of days: ");
                                int days = user.nextInt();
                                user.nextLine();

                                double cost = selectedCar.calculateRentalCost(days);
                                totalRentalCost += cost;

                                selectedCar.rentItem();

                                RentalRecord record = new RentalRecord(currentCustomer.getName(), selectedCar.getModel(), cost);
                                rentalRecords.add(record);
                                record.printReceipt();


                            } else {
                                System.out.println("Error: This Car Is Already Rented");


                            }
                        }
                    } else {
                        System.out.println("Available Trucks:");
                        System.out.println("NOTE: 200 Insurance Will Be Applied To Trucks With A Load Heavier Than 5 Tons");
                        System.out.println();
                        int count = 1;
                        for (Truck t : trucks) {
                            System.out.print(count++ + ". ");
                            t.displayInfo();
                            System.out.println();
                        }
                        System.out.print("Enter The Number Of The Truck You Want To rent: ");
                        int index = user.nextInt() - 1;
                        user.nextLine();

                        if (index >= 0 && index < trucks.size()) {
                            Truck selectedTruck = trucks.get(index);

                            if (trucks.get(index).isAvailable()) { //---->(CHECK AVAILABILTY)
                                System.out.print("Enter Number Of Days: ");
                                int days = user.nextInt();
                                user.nextLine();

                                double cost = selectedTruck.calculateRentalCost(days);
                                totalRentalCost += cost;

                                selectedTruck.rentItem();

                                RentalRecord record = new RentalRecord(currentCustomer.getName(), selectedTruck.getModel(), cost);
                                rentalRecords.add(record);
                                record.printReceipt();

                                System.out.println();

                            } else {
                                System.out.println("Error: This Truck Is Already Rented");

                            }
                        }
                    }
                    break;

//2.(RETURN)//

                case 2:
                    System.out.println("1. Return Car | 2. Return Truck");
                    int retCategory = user.nextInt();
                    user.nextLine();
                    System.out.println();

                    if (retCategory == 1) {
                        int count = 1;
                        for (Car c : cars) {
                            System.out.print(count++ + ". ");
                            c.displayInfo();
                            System.out.println();
                        }
                        System.out.print("Select car to return: ");
                        int index = user.nextInt() - 1;
                        user.nextLine();
                        System.out.println();

                        if (index >= 0 && index < cars.size())
                            cars.get(index).returnItem();
                    } else {
                        int count = 1;
                        for (Truck t : trucks) {
                            System.out.print(count++ + ". ");
                            t.displayInfo();
                            System.out.println();
                        }
                        System.out.print("Select truck to return: ");
                        int index = user.nextInt() - 1;
                        user.nextLine();

                        if (index >= 0 && index < trucks.size())
                            trucks.get(index).returnItem();
                    }
                    break;

                case 3:
                    running = false; //---->(LOOP CLOSED)
                    System.out.println("Goodbye!");
                    break;
            }
        }
        user.close();
    }
}










