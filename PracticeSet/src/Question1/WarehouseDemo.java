package Question1;

class WarehouseDemo {
    public static void main(String[] args) {
        ColdBox box = new ColdBox(101, 500);
        box.displayInfo();
        box.adjustTemp(-5);
    }
}
