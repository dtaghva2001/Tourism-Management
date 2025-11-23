

import java.util.Scanner;

public class ResidentialPlaceFactory
{

    public static ResidentialPlace getResidentialPlace(String kind)
    {
        /**
         * initializing the residential place
         */
        Scanner scanner = new Scanner(System.in);
        System.out.println("please enter the residential place name");
        String name = scanner.nextLine();
        System.out.println("great! now please enter the capacity");
        int capacity = scanner.nextInt();
        System.out.println("great! now please enter the number of stars you want");
        int star = scanner.nextInt();
        System.out.println("please enter the price for each night");
        int price = scanner.nextInt();
        /**
         * there was no factory pattern until here; just simple input and output
         * now our factory starts producing residential places
         * and it may generate good ones!
         */
        if(kind.equalsIgnoreCase("TraditionalHome"))
            return new TraditionalHome(name, capacity, star, price);
        else if(kind.equalsIgnoreCase("Hotel"))
            return new Hotel(name, capacity, star, price);
        else
            return new Motel(name, capacity, star, price);
    }
}
