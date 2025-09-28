import java.util.Scanner;
public class GSTDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GST gst1 = GST.getInstance();
        System.out.println("Current GST value: "+ gst1.getGstRate());
        GST gst2 = GST.getInstance();
        System.out.println("Enter new GST value: ");
        double newGST = scanner.nextDouble();
        gst2.setGstRate(newGST);
        System.out.println("GST from gst1: "+ gst2.getGstRate());
        System.out.println("GST from gst2: "+ gst1.getGstRate());
        System.out.println("Are gst1 and gst2 objects same ? "+ (gst1 == gst2));
    }
}
