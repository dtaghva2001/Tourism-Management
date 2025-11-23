import java.io.Console;
import java.util.Scanner;

public class Admin extends Person {
    private static Admin instance;
    private boolean isManagerSet;
    private Admin(String username, String password) {
        super(username, password);
        isManagerSet = false;
    }
    public static Admin getInstance(String username, String password)
    {
        if(instance == null)
             instance = new Admin(username, password);
        return instance;
    }

    @Override
    public void menu() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("1) add tour");
        System.out.println("2) set tourism manager");
        System.out.println("3) remove user");
        int inp = scanner.nextInt();
        switch (inp)
        {
            case 1:addTour();
            break;
            case 2:setManager();
            break;
            case 3:removeUser();
            break;
        }

    }

    @Override
    public String getRole() {
        return "Admin";
    }


    private void removeUser() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("please enter the user name");
        String name = scanner.nextLine();
        TravelSystem.removePerson(name);
    }

    private void setManager() {
        Console c = System.console();
        System.out.println("please enter the manager name");
        String name = c.readLine();
        System.out.println("please enter the manager password");
        char[] passwordChar = c.readPassword();
        String password = String.valueOf(passwordChar);
        TourismManager manager = TourismManager.getManagerInstance(name, password);
        TravelSystem.addManager(manager);
        System.out.println("manager is set");
        isManagerSet = true;
    }

    public void addTour()
    {
        Tour t = Tour.getTour();
        TravelSystem.addTour(t);
    }
}
