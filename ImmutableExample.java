import java.util.Objects;

public class ImmutableExample {
    public static void main(String[] args) {
        Address address = new Address("Moscow", "Tverskaya", 10);
        Person person = new Person("Elena", address);

        System.out.println("Initial person: " + person);

        address.setCity("Saint Petersburg");
        address.setStreet("Nevsky Prospekt");
        address.setHouseNumber(25);

        System.out.println("After changing original address: " + person);

        Address addressFromPerson = person.getAddress();
        addressFromPerson.setCity("Kazan");
        addressFromPerson.setStreet("Bauman");
        addressFromPerson.setHouseNumber(7);

        System.out.println("After changing address returned by getter: " + person);
    }
}

final class Person {
    private final String name;
    private final Address address;

    public Person(String name, Address address) {
        this.name = Objects.requireNonNull(name, "name must not be null");
        this.address = new Address(Objects.requireNonNull(address, "address must not be null"));
    }

    public String getName() {
        return name;
    }

    public Address getAddress() {
        return new Address(address);
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", address=" + address +
                '}';
    }
}

class Address {
    private String city;
    private String street;
    private int houseNumber;

    public Address(String city, String street, int houseNumber) {
        this.city = city;
        this.street = street;
        this.houseNumber = houseNumber;
    }

    public Address(Address other) {
        this(other.city, other.street, other.houseNumber);
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public int getHouseNumber() {
        return houseNumber;
    }

    public void setHouseNumber(int houseNumber) {
        this.houseNumber = houseNumber;
    }

    @Override
    public String toString() {
        return "Address{" +
                "city='" + city + '\'' +
                ", street='" + street + '\'' +
                ", houseNumber=" + houseNumber +
                '}';
    }
}
