import java.util.Date;
import java.util.InputMismatchException;
import java.util.Scanner;

public class TourismManager extends Person {
    private static TourismManager manager;
    private int money;


    private TourismManager(String username, String password)
    {
        super(username, password);
    }

    @Override
    public void menu() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("1)add tour leader");
        System.out.println("2) contract airplane company");
        System.out.println("3) calculate the company income");
        System.out.println("4) pay tour leader salary");
        System.out.println("5) edit tour info and set price");
        System.out.println("6)change username");
        System.out.println("7)change password");
        System.out.println("8)log out");
        int inp = 0;
        try {
             inp = scanner.nextInt();
        }catch (InputMismatchException e)
        {
            TravelSystem.menu();
        }
        switch (inp)
        {
            case 1: addTourLeader();
            break;
            case 2: contractTransportationCompany();
            break;
            case 3: calculateCompanyIncome();
            break;
            case 4: setTourLeaderSalary();
            break;
            case 5: editTourInfoAndSetPrice();
            break;
            case 6: changeUsername();
            break;
            case 7: changePassword();
            break;
            case 8: TravelSystem.menu();
            break;
            default:menu();
            break;
        }

    }

    private void editTourInfoAndSetPrice() {
        System.out.println("please enter your tour name");
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        for (Tour t: TravelSystem.getTours())
            if(t.getName().equalsIgnoreCase(name))
            {
                TravelSystem.removeTour(t);
                TravelSystem.addTour(Tour.getTour());
            }
    }

    @Override
    public String getRole() {
        return "manager";
    }

    private void calculateCompanyIncome()
    {
        int income = 0;
        for (Tour t: TravelSystem.getTours())
            if(t.getDate().comesBefore(new Date()))
            {
                income += t.getPrice();
            }
        System.out.println("the income is " + income);
        menu();
    }

    private void contractTransportationCompany()
    {
        TravelSystem.addTransportationCompany();
    }

    private void addTourLeader()
    {
        /**
         * this means adding tour leader to people
         * and setting her/him to a tour
         * so we should first check if tour with this name exists!
         */
        System.out.println("please enter your tour name");
        Scanner scanner = new Scanner(System.in);
        String tourName = "";
        try {
             tourName = scanner.nextLine();
        }catch (InputMismatchException e)
        {
            e.printStackTrace();
            menu();
        }

        for (Tour t: TravelSystem.getTours())
        {
            if(t.getName().equalsIgnoreCase(tourName))
            {
                System.out.println("great! now please select your tour guide");
                for (Person p: TravelSystem.getPeople())
                {
                    if(p instanceof TourLeader)
                    {
                        System.out.println(p);
                        System.out.println("do you want this person to guide your tour?");
                        System.out.println("1) Yes\n 2)No");
                        try {
                            int inp = scanner.nextInt();
                            if(inp == 1)
                            {
                                /**
                                 * we know this down cast is valid
                                 */
                                t.setTourLeader((TourLeader) p);
                                menu();
                                break;
                            }
                        }catch (InputMismatchException e)
                        {
                            System.out.println("an error was accrued");
                            menu();
                        }
                    }
                }
                menu();
                break;
            }
        }

    }
    public void setTourLeaderSalary()
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("please enter the wage you want to pay for every tour leader");
        try {
            int wage = scanner.nextInt();
            for (Person p: TravelSystem.getPeople())
            {
                if(p instanceof TourLeader)
                {
                    ((TourLeader)p).setSalary(wage);
                }
            }
        }catch (InputMismatchException e)
        {
            menu();
        }
    }

    public static TourismManager getManagerInstance(String username, String password)
    {
        if(manager == null)
        {
            manager = new TourismManager(username, password);
        }
        return manager;
    }

}
