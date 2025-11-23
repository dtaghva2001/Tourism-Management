
public class Voucher
{
    private String info;
    private int vPrice;
    private Voucher(String info, int vPrice)
    {
        this.info = info;
        this.vPrice = vPrice;
    }

    public static Voucher getVoucher(ResidentialPlace place)
    {
        if(place instanceof Hotel)
        {
            return new Voucher("Hotel", 50);
        }
        else if(place instanceof Motel)
        {
            return new Voucher("Motel", 20);
        }
        else
        {
            return new Voucher("FriendlyHouse", 10);
        }
    }
}
