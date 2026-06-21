package Question1;

abstract class StorageUnit {
    protected int id;
    protected double capacity;

    public StorageUnit(int id, double capacity) {
        this.id = id;
        this.capacity = capacity;
    }

    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Capacity: " + capacity + " cubic meters");
    }
}