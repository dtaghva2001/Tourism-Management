public class PersonFactory
{
    public static Person getPerson(String kind, String name, String password)
    {
        if(kind.equalsIgnoreCase("Admin"))
            return Admin.getInstance(name, password);
        else if(kind.equalsIgnoreCase("TourismManager"))
            return TourismManager.getManagerInstance(name, password);
        else if(kind.equalsIgnoreCase("TourGuide"))
            return new TourLeader(name, password);
        else if(kind.equalsIgnoreCase("TransportationManager"))
            return new TransportationCompanyManager(name, password);
        else
            return new Tourist(name, password);
    }
}
