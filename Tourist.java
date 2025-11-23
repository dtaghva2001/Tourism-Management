import java.util.*;

public class Tourist extends Person
{
    private List<Tour> toursList;
    public Tourist(String username, String password) {
        super(username, password);
        setMoney(100);
        toursList = new ArrayList<>();
    }
    private int money = 0;
    public void setMoney(int money)
    {
        this.money += money;
    }
    @Override
    public void menu() {
        System.out.println("1) show tour list");
        System.out.println("2) delete tour from my tours");
        Scanner scanner = new Scanner(System.in);
        int inp = 0;
        try {
             inp = scanner.nextInt();
        }catch (InputMismatchException e)
        {
            menu();
        }
        switch (inp)
        {
            case 1:showTourList();
            break;
            case 2: deleteTour();
            break;
            default: menu();
            break;
        }
    }

    private void deleteTour()
    {
        System.out.println("please enter your tour name");
        Scanner scanner = new Scanner(System.in);
        String name = "@@@";
        try {
             name = scanner.nextLine();
        }catch (InputMismatchException e)
        {
            System.out.println("unable to remove tour");
            menu();
        }
        for (Tour t: toursList)
            if(t.getName().equals(name))
            {
                if(t.getEndingDate().comesBefore(new Date()))
                {
                    int price = (int) (0.7 * t.getPrice());
                    this.money += price;
                }
                menu();
            }
    }

    private void showTourList()
    {
        System.out.println("please select the options that you want for tour showing");
        System.out.println("1) i like it, 0) i don't care");
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("please enter the minimum number of stars you want");
            int star = scanner.nextInt();
            System.out.println("please enter the maximum price you want to spend");
            int money = scanner.nextInt();
            for (Tour t: TravelSystem.getTours())
                if(t.getResidentialPlace().getNumberOfStars() >= star)
                    if(t.getPrice() < money)
                    {
                        System.out.println("great! now please enter 1 to choose");
                        System.out.println("enter 0 to continue");
                        int inp = scanner.nextInt();
                        if(inp == 1)
                        {
                            if(t.getPrice() > this.money)
                            {
                                System.out.println("you can't afford it! please charge your account");
                            }
                            else
                            {
                                if(t.getLeaderSet())
                                {
                                    System.out.println("great! your name will be reserved fpr tour");
                                    this.money -= t.getPrice();
                                }
                                else
                                {
                                    System.out.println("your tour leader is not set yet!");
                                }
                            }
                            menu();
                        }
                    }

        }catch (InputMismatchException e)
        {
            menu();
        }




    }

    @Override
    public String getRole() {
        return "tourist";
    }
}
