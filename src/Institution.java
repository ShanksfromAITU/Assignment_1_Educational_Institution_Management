public class Institution {

    private String name;
    private String city;

    // Конструктор
    public Institution(String name, String city) {
        this.name = name;
        this.city = city;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    // Метод
    public void displayInfo() {
        System.out.println(
                "Institution: " + name +
                        ", City: " + city
        );
    }
}
