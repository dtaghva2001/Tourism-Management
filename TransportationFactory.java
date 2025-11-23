

import java.util.Scanner;

public class TransportationFactory {
    public static Transportation getTransportation(String kind)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("please set the transportation start time");
        DateAndTime start = DateAndTime.getDayAndTime();
        System.out.println("please set the transportation end time");
        DateAndTime end = DateAndTime.getDayAndTime();
        System.out.println("please enter the transportation capacity");
        int capacity = scanner.nextInt();
        System.out.println("now please enter the ticket price");
        int price = scanner.nextInt();

        if(kind.equalsIgnoreCase("plane"))
            return new PlaneTransportation(start, end, price, capacity);
        else
            return new TrainTransportation(start, end, price, capacity);

    }
}
