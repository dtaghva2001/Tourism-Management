import java.util.Scanner;

public class TransportationCompanyFactory {
    public static TransportationCompany getTransportationCompany() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("please enter your transportation kind");
        String kind = scanner.next();
        System.out.println("please enter  your transportation company name");
        String name = scanner.next();
        if(kind.equalsIgnoreCase("Plane"))
            return new PlaneTransportationCompany(name);
        else
            return new TrainTransportationCompany(name);
    }
}
