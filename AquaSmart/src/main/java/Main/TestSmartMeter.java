

package main;

import model.SmartMeter;

public class TestSmartMeter {

    public static void main(String[] args) {

        SmartMeter meter = new SmartMeter("MT001", 100);

        // Consume enough credit to close the valve
        meter.recordConsumption(5);

        System.out.println("Valve Open: " + meter.isValveOpen());

        // Load more credit
        meter.loadToken(500);

        System.out.println("Valve Open After Loading Token: "
                + meter.isValveOpen());

    }
}
