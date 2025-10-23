package refactoring.bridge.example;

import refactoring.bridge.example.devices.Device;
import refactoring.bridge.example.devices.Radio;
import refactoring.bridge.example.devices.Tv;
import refactoring.bridge.example.remotes.AdvancedRemote;
import refactoring.bridge.example.remotes.BasicRemote;

public class Demo {
    public static void main(String[] args) {
        testDevice(new Tv());
        testDevice(new Radio());
    }

    public static void testDevice(Device device) {
        System.out.println("Tests with basic remote.");
        BasicRemote basicRemote = new BasicRemote(device);
        basicRemote.power();
        device.printStatus();

        System.out.println("Tests with advanced remote.");
        AdvancedRemote advancedRemote = new AdvancedRemote(device);
        advancedRemote.power();
        advancedRemote.mute();
        device.printStatus();
    }
}