public class Student {
    // Private attributes
    private int rollNumber;
    private String name;
    private String branch;

    // Default constructor
    public Student() {
        // Default values can be assigned if needed
        this.rollNumber = 0;
        this.name = "";
        this.branch = "";
    }

    // Parameterized constructor
    public Student(int rollNumber, String name, String branch) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.branch = branch;
    }

    // Getter for rollNumber
    public int getRollNumber() {
        return rollNumber;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for branch
    public String getBranch() {
        return branch;
    }

    // Setter for rollNumber
    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Setter for branch
    public void setBranch(String branch) {
        this.branch = branch;
    }

    // Method to display student info
    public void displayInfo() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("Branch: " + branch);
    }

    // Main method for testing
    public static void main(String[] args) {
        // Using parameterized constructor
        Student s1 = new Student(101, "Alice", "Computer Science");
        s1.displayInfo();

        // Using default constructor and setters
        Student s2 = new Student();
        s2.setRollNumber(102);
        s2.setName("Bob");
        s2.setBranch("Mechanical");
        s2.displayInfo();
    }
}
