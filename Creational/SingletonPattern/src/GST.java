public class GST {
    public static final double DEFAULT_GST_RATE = 18.0;
    private double gstRate;
    private static GST instance;
    private GST(double gstRate) {
        this.gstRate = gstRate;
    }
    public static GST getInstance() {
        if (instance == null) {
            instance = new GST(DEFAULT_GST_RATE);
        }
        return instance;
    }
    public double getGstRate() {
        return gstRate;
    }
    public void setGstRate(double gstRate) {
        this.gstRate = gstRate;
    }
}
