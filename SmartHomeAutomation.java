abstract class Device {
    final int deviceId;

    Device(int deviceId) {
        this.deviceId = deviceId;
    }

    void switchOff() {
        System.out.println("Device " + deviceId + " is OFF");
    }

    abstract void switchOn();
}

class Light extends Device {
    Light(int id) {
        super(id);
    }

    void switchOn() {
        System.out.println("Light " + deviceId + " is ON");
    }
}

class Fan extends Device {
    Fan(int id) {
        super(id);
    }

    void switchOn() {
        System.out.println("Fan " + deviceId + " is ON at speed 1");
    }
}

class AirConditioner extends Device {
    AirConditioner(int id) {
        super(id);
    }

    void switchOn() {
        System.out.println("AC " + deviceId + " is ON at 24 degrees");
    }
}

public class SmartHomeAutomation {
    public static void main(String[] args) {
        Device d1 = new Light(1);
        Device d2 = new Fan(2);
        Device d3 = new AirConditioner(3);

        d1.switchOn();
        d1.switchOff();
        d2.switchOn();
        d2.switchOff();
        d3.switchOn();
        d3.switchOff();
    }
}
