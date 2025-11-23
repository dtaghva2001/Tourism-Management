

public abstract class Transportation
{

    private DateAndTime arrival;
    private DateAndTime departure;
    private int capacity;
    private Ticket ticket;

    public Transportation(DateAndTime arrival, DateAndTime departure, int price, int capacity) {
        this.arrival = arrival;
        this.departure = departure;
        this.ticket = new Ticket(price);
        this.capacity = capacity;
    }

    public abstract int getPrice();

    public int getCapacity()
    {
        return capacity;
    }


    private static class Ticket
    {
        private int price;
        public Ticket(int price)
        {
            this.price = price;
        }
    }
}
