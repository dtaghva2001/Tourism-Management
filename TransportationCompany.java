import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public abstract class TransportationCompany
{
    private String name;
    private Set<Transportation> transportation;

    public TransportationCompany(String name)
    {
        this.name = name;
        this.transportation = new HashSet<>();
    }
    public void addTransportation()
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("please enter the transportation you want");
        Transportation t = TransportationFactory.getTransportation(scanner.next());
        transportation.add(t);
    }
    public String getName()
    {
        return name;
    }
}
