package Question1;

class ColdBox extends StorageUnit implements Refrigerated {
    private int currentTemp;

    public ColdBox(int id, double capacity) {
        super(id, capacity);
    }
    @Override
    public void adjustTemp(int temperature) {
        currentTemp = temperature;
        System.out.println("Temperature adjusted to " + currentTemp + "°C");
    }
}