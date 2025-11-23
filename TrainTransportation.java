

public class TrainTransportation extends Transportation {
    protected TrainTransportation(DateAndTime arrival, DateAndTime departure, int price, int capacity) {
        super(arrival, departure, price, capacity);
    }

    @Override
    public int getPrice() {
        return 200;
    }
}
