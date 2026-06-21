package Question5;

public class Main {
    public static void main(String[] args) {
        // Polymorphism in action: Storing different child objects in a parent array
        ElectronicDevice[] officeDevices = { new Printer(), new Scanner() };

        System.out.println("=== Initializing Office Devices ===");

        // Loop treats every item simply as an 'ElectronicDevice'
        for (ElectronicDevice device : officeDevices) {
            // Java looks at the ACTUAL object type at runtime and runs the correct version
            device.powerOn();
        }
    }
}
