import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.regex.Pattern;

public class TourLeader extends Person {
    private int salary;
    private String bio;
    private long phoneNo;
    private String emailAddress;

    public TourLeader(String username, String password) {
        super(username, password);
        setBio();
        setPhoneNo();
        setEmailAddress();

    }

    private void setBio()
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("please enter your bio");
        String bio = scanner.nextLine();
        this.bio = bio;

    }
    private void setPhoneNo()
    {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("please enter your phone number");
            long no = scanner.nextLong();
            this.phoneNo = no;
        }catch (InputMismatchException e)
        {
            menu();
        }
    }
    private void setEmailAddress()
    {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("please enter your email");
            String email = scanner.nextLine();
            if(isValid(email))
            {
                System.out.println("great! your email is set");
            }
            else
                setEmailAddress();
        }catch (InputMismatchException e)
        {
            setEmailAddress();
        }
    }

    private boolean isValid(String email)
    {
        final Pattern EMAIL_REGEX = Pattern.compile("[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?"
                , Pattern.CASE_INSENSITIVE);
        return EMAIL_REGEX.matcher(email).matches();
    }

    public void setSalary(int salary)
    {
        this.salary = salary;
    }


    @Override
    public void menu() {
        System.out.println("1)change bio");
        System.out.println("2)change phone number");
        System.out.println("3) change username");
        System.out.println("4) change password");
        Scanner scanner = new Scanner(System.in);
        int input = -1;
        try {
            input = scanner.nextInt();
        }catch (InputMismatchException e)
        {
            menu();
        }
        switch (input)
        {
            case 1:changeBio();
            break;
            case 2:changePhoneNo();
            break;
            case 3:changeUsername();
            break;
            case 4:changePassword();
            break;
            default: menu();
            break;
        }

    }

    private void changePhoneNo()
    {
        setPhoneNo();
    }

    private void changeBio()
    {
        setBio();
    }

    @Override
    public String getRole() {
        return "TourGuide";
    }
}
