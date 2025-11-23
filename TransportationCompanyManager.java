public class TransportationCompanyManager extends Person {
    private TransportationCompany company;
    public TransportationCompanyManager(String name, String password) {
        super(name, password);
        this.company = TransportationCompanyFactory.getTransportationCompany();
    }

    @Override
    public void menu()
    {
        System.out.println("you don't have any options here");
        TravelSystem.menu();

    }

    @Override
    public String getRole() {
        return "TransportationManager";
    }
}
