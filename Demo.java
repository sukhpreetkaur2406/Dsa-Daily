// Java program to demonstrate the 'this' keyword
class Demo {
    private String name;
    private int age;

    // Constructor using 'this' keyword
    public Demo(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to display details
    public void display() {
        this.show();
    }

    // Private method to print details
    private void show() {
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
    }

    // Method returning current class instance
    public Demo getInstance() {
        return this;
    }

    // Method to demonstrate instance passing
    public void printInstance(Demo obj) {
        System.out.println("Instance method called for: " + obj.name);
    }

    // Main method
    public static void main(String[] args) {
        Demo obj = new Demo("Alice", 25);
        obj.display();
        obj.printInstance(obj.getInstance());
    }
}
