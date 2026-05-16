//purpose: to manage customer identity and contact info
public class Customer {
    //====ATTRIBUTES====//
    private String name;
    private String phoneNumber;
    private String note;


    //====ConstructorOverloading====//
    public Customer() {
    }

    public Customer(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    //====MethodOverloading====//
    //METHOD(1)-Standard Registration-
    public boolean register(String name, String phoneNumber) {
        // Validation check to ensure fields are not empty
        if (name != null && !name.isEmpty() && phoneNumber != null && !phoneNumber.isEmpty()) {
            this.name = name;
            this.phoneNumber = phoneNumber;
            System.out.println(" Customer : " + name + " has been registered successfully.");
            return true;
        } else {
            System.out.println(" Error : Name and Phone Number Must Be Filled");
            return false;
        }
    }

    //METHOD(2) Registration with Special Notes
    public boolean register(String name, String phoneNumber, String specialNote) {
        if (name != null && !name.isEmpty() && phoneNumber != null && !phoneNumber.isEmpty()) {
            this.name = name;
            this.phoneNumber = phoneNumber;
            this.note = specialNote;
            System.out.println("Special Registration: " + name + " [Note: " + specialNote + "]");
            return true;
        } else {
            return false;
        }
    }

    //=====GETTERS AND SETTERS=====//

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }


}