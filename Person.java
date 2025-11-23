import java.util.InputMismatchException;
import java.util.Scanner;

public abstract class Person
{
    private String username;
    private String password;

    public Person(String username, String password) {
        this.username = username;
        this.password = password;
    }


    public abstract void menu();

    public void changeUsername()
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("please enter your previous username");
        String prevUsername = "SomePersonInSomewhere";
        try {
             prevUsername = scanner.nextLine();
        }catch (InputMismatchException e)
        {
            menu();
        }
        if(getUsername().equalsIgnoreCase(prevUsername))
        {
            System.out.println("great. please enter your new username");
            try {
                this.username = scanner.nextLine();
            }catch (Exception e)
            {
                menu();
            }
        }
        else
        {
            menu();
        }
    }
    public void changePassword()
    {
        Scanner scanner = new Scanner(System.in);
        String prevPassword = "1234";
        System.out.println("enter your previous password");
        try {
            prevPassword = scanner.nextLine();
        }catch (InputMismatchException e)
        {
            menu();
        }
        if(getPassword().equalsIgnoreCase(prevPassword))
        {
            System.out.println("great, now please enter your new password");
            try {
                this.password = scanner.nextLine();
            }catch (Exception e)
            {
                menu();
            }
        }
        else
        {
            menu();
        }
    }
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public abstract String getRole();
    public String toString()
    {
        return getRole() + "@" + getUsername() + "@" + getPassword();
    }

}
