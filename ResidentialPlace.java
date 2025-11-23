import javafx.application.HostServices;

public abstract class ResidentialPlace
{
    private String name;
    private int capacity;
    private int numberOfStars;
    private int priceForNight;
    private Voucher voucher;
    public ResidentialPlace(String name, int capacity, int numberOfStars, int priceForNight)
    {
        this.name = name;
        this.capacity = capacity;
        this.numberOfStars = numberOfStars;
        this.priceForNight = priceForNight;
        this.voucher = Voucher.getVoucher(this);
    }

    public int getPrice()
    {
        if(this instanceof Hotel)
            return 500 + numberOfStars * 50;
        else if(this instanceof Motel)
            return 300 + numberOfStars * 40;
        else
            return 100 + numberOfStars * 10;
    }

    public int getCapacity()
    {
        return capacity;
    }
    public int getNumberOfStars()
    {
        return numberOfStars;
    }

}
