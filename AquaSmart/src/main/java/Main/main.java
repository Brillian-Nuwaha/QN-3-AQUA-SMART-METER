package Main;
import model.SmartMeter;
public class main {
    public static void main(String[] args) {
        SmartMeter meter = new SmartMeter("MT001", 1000);
        System.out.println("Initial Credit: " +
                meter.getCreditBalance());
        meter.recordConsumption(10);
        System.out.println("Balance After Consumption: " +
                meter.getCreditBalance());
        meter.recordConsumption(20);
        System.out.println("Valve Open: " +
                meter.isValveOpen());
        meter.loadToken(3000);
        System.out.println("New Balance: " +
                meter.getCreditBalance());
        System.out.println("Valve Open: " +
                meter.isValveOpen());
    }
}
