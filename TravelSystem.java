import java.io.*;
import java.util.*;

public class TravelSystem
{
    private static List<Person> people = new ArrayList<>();
    private static List<Tour> tours = new ArrayList<>();
    private static List<TransportationCompany> transportationCompanies = new ArrayList<>();
    private static File peopleFile = new File("files\\people.txt");
    private static File tourFile = new File("files\\tours.txt");


    public static void main(String[] args) {
        menu();
    }

    public static void menu()
    {
        try {
            initFiles();
        } catch (IOException e) {
            e.printStackTrace();
        }
        Scanner scanner = new Scanner(System.in);
        System.out.println("1) register");
        System.out.println("2) login");
        try
        {
            int inp = scanner.nextInt();
            if(inp == 1)
                register();
            else if(inp == 2)
                login();
            else
                throw new InputMismatchException("!invalid number");
        }
        catch (InputMismatchException e)
        {
            SystemMethodsWrittenByMe.clearScreen();
            System.out.println("enter a valid integer value please");
            menu();
        }
    }

    private static void initFiles() throws IOException {
        Scanner fileReader = new Scanner(peopleFile);
        while (fileReader.hasNextLine())
        {
            String reader = fileReader.nextLine();
            String[]spiltReader = reader.split("@");
            String kind = spiltReader[0];
            Person p = PersonFactory.getPerson(kind, spiltReader[1], spiltReader[2]);
            people.add(p);
        }
        Scanner fileReader2 = new Scanner(tourFile);
        while (fileReader2.hasNextLine())
        {
            String reader = fileReader2.nextLine();
            String[]spiltReader = reader.split("@");
            Tour tour = new Tour(spiltReader[0], ResidentialPlaceFactory.getResidentialPlace(spiltReader[1]),
                    TransportationFactory.getTransportation(spiltReader[2]), DateAndTime.getDateAndTimeFromFile(spiltReader[3]),
                    DateAndTime.getDateAndTimeFromFile(spiltReader[4]));
            tours.add(tour);
        }

    }

    private static String[]askNameAndPassword()
    {
        String[]nameAndPassword = new String[3];
        Console c = System.console();
        System.out.println("please enter your username");
        String name = c.readLine();
        nameAndPassword[0] = name;
        System.out.println("please enter your password");
        char[]password = c.readPassword();
        if(isValidPassword(password))
        {
            nameAndPassword[1] = String.valueOf(password);
        }
        else
        {
            askNameAndPassword();
            System.out.println("invalid password");
        }

        System.out.println("please enter your role");
        String role = c.readLine();
        nameAndPassword[2] = role;
        return nameAndPassword;
    }

    private static boolean isValidPassword(char[] password)
    {
        String s = String.valueOf(password);
        for (int i = 0; i < s.length(); i++) {
            for (int j = 'A'; j < 'Z'; j++) {
                if(s.charAt(i) == j)
                    return true;
            }
        }
        return false;
    }

    private static void login() {
        String[]nameAndPassword = askNameAndPassword();
        for (Person p: people)
        {
            if(p.getUsername().equals(nameAndPassword[0]))
            {
                if(p.getPassword().equals(nameAndPassword[1]))
                {
                    if(p.getRole().equals(nameAndPassword[2]))
                    {
                        p.menu();
                        break;
                    }
                }
            }
        }
        System.out.println("the name and password doesn't match");
        menu();

    }

    private static void register() {
        String[]nameAndPassword = askNameAndPassword();
        for (Person p: people)
            if(p.getUsername().equals(nameAndPassword[0])) {
                System.out.println("person with current username exists");
                System.out.println("please enter another one");
                menu();
            }
        Person p = PersonFactory.getPerson(nameAndPassword[2], nameAndPassword[0], nameAndPassword[1]);
        people.add(p);
        p.menu();

    }


    public static void addManager(TourismManager manager) {
        people.add(manager);
        try {
            FileWriter writer = new FileWriter(peopleFile, true);
            writer.write(manager.toString());
        } catch (IOException e) {
            menu();
            System.out.println("unable to add manager");
        }
    }

    public static void addTour(Tour tour)
    {
        tours.add(tour);
        try {
            FileWriter writer = new FileWriter(tourFile, true);
            writer.write(tour.toString());
        } catch (IOException e) {
            menu();
            System.out.println("unable to add manager");
        }
    }
    public static List<Tour> getTours()
    {
        return tours;
    }
    public static List<Person> getPeople()
    {
        return people;
    }


    public static void removePerson(String name)
    {
        people.removeIf(p -> p.getUsername().equalsIgnoreCase(name));
    }

    public static void removeTour(Tour t)
    {
        tours.remove(t);
    }

    public static void addTransportationCompany()
    {
        TransportationCompany t = TransportationCompanyFactory.getTransportationCompany();
        transportationCompanies.add(t);
    }
}
