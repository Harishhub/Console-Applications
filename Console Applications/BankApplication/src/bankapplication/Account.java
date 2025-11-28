
package bankapplication;


public class Account {
    public String name;
    public String accountType;
    public int age;
    public String fatherName;
    public String address;
    public long phoneNumber;

    // Constructor to initialize account details
    public Account(String name, String accountType, int age, String fatherName, String address, long phoneNumber) {
        this.name = name;
        this.accountType = accountType;
        this.age = age;
        this.fatherName = fatherName;
        this.address = address;
        this.phoneNumber = phoneNumber;
       
    }

    // Method to show account details
    public void showDetails() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Name: " + name);
        System.out.println("Account Type: " + accountType);
        System.out.println("Age: " + age);
        System.out.println("Father Name: " + fatherName);
        System.out.println("Address: " + address);
        System.out.println("Phone Number: " + phoneNumber);
       
    }
}


