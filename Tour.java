import java.util.Scanner;

public class Tour
{
    private String name;
    private ResidentialPlace residentialPlace;
    private Transportation transportation;
    private DateAndTime startingDate;
    private DateAndTime endingDate;
    private TourLeader leader;
    private boolean leaderIsSet;
    private int capacity;

    public int price;

    public Tour(String name ,ResidentialPlace residentialPlace, Transportation transportation, DateAndTime startingDate, DateAndTime endingDate)
    {
        this.name = name;
        this.residentialPlace = residentialPlace;
        this.transportation = transportation;
        this.startingDate = startingDate;
        this.endingDate = endingDate;
        this.leaderIsSet = false;
        price = transportation.getPrice() + (residentialPlace.getPrice() * numberOfStayingDays()) + 600;
        capacity = Math.min(this.transportation.getCapacity(), this.residentialPlace.getCapacity());
    }


    private int numberOfStayingDays()
    {
        return endingDate.getDay() - startingDate.getDay();
    }

    public void setTourLeader(TourLeader leader)
    {
        this.leader = leader;
        this.leaderIsSet = true;
    }

    public DateAndTime getDate()
    {
        return endingDate;
    }

    public int getPrice()
    {
        return price;
    }
    public static Tour getTour()
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("please enter your tour name");
        String name = scanner.nextLine();
        System.out.println("please enter the kind of place you want");
        String placeKind = scanner.next();
        ResidentialPlace placeToStay = ResidentialPlaceFactory.getResidentialPlace(placeKind);
        System.out.println("great, now please enter the type of transportation you want");
        String transportationKind = scanner.nextLine();
        Transportation tourTransportation = TransportationFactory.getTransportation(transportationKind);
        System.out.println("please enter the starting date of your vacation");
        DateAndTime start = DateAndTime.getDayAndTime();
        System.out.println("please select the date and time of departure");
        DateAndTime end = DateAndTime.getDayAndTime();
        return new Tour(name,placeToStay,tourTransportation, start, end);
    }

    public String getName()
    {
        return name;
    }
    public Transportation getTransportation()
    {
        return transportation;
    }

    public ResidentialPlace getResidentialPlace() {
        return residentialPlace;
    }

    public boolean getLeaderSet()
    {
        return leaderIsSet;
    }

    public DateAndTime getEndingDate()
    {
        return endingDate;
    }
}
