package Question4;

public class Main {
    public static void main(String[] args) {
        // Primitive double array containing 7 days of sales data
        double[] weeklySalesData = {1420.50, 980.00, 1150.75, 1640.25, 895.40, 2300.00, 1980.10};

        // Instantiate the file management object and run the export
        SalesRecorder recorder = new SalesRecorder("weekly_sales.txt");
        recorder.exportWeeklyLog(weeklySalesData);
    }
}