public class Passenger {
    private int passengerId;
    private String name;
    private String phone;

    public Passenger(int passengerId, String name, String phone) {
        this.passengerId = passengerId;
        this.name = name;
        this.phone = phone;
    }

    public int getPassengerId() {
        return passengerId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public String toString() {
        return "Passenger ID: " + passengerId
                + ", Name: " + name
                + ", Phone: " + phone;
    }
}
