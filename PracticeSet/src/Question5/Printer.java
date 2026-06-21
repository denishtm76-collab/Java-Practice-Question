package Question5;

class Printer extends ElectronicDevice {
    @Override
    public void powerOn() {
        System.out.println("Printer: Warming up ink jets and spinning drums... Ready.");
    }
}
