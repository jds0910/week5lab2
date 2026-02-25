public class Hub<T> {
    private T device;

    public void storeDevice(T item) {
        device = item;
    }

    public T getDevice() {
        return device;
    }

    public void statusReport() {
        if (device != null) {
            System.out.println(device.toString());
        }

    }
}