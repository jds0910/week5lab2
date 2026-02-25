public class devicetester {
    public static void main(String[] args) {
        Smartdevice device = new Smartdevice("device");
        device.setPowerOn(true);

        Hub<Smartdevice> hub = new Hub<>();
        hub.storeDevice(device);
        hub.statusReport();

    }
}