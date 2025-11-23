

public class PlaneTransportation extends Transportation {
    protected PlaneTransportation(DateAndTime arrival, DateAndTime departure, int price, int capacity) {
        super(arrival, departure, price, capacity);
    }

    @Override
    public int getPrice() {
        return 500;
    }

}
