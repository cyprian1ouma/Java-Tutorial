
class cars {

    private String brand;
    private String model;
    private int year;
    private String color;
    private String name;
    private String country;
    private String type;

    public cars(String brand, String model, int year, String color, String name, String country, String type) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.name = name;
        this.country = country;
        this.type = type;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public String getColor() {
        return color;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public String getType() {
        return type;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setType(String type) {
        this.type = type;
    }

    public static void main(String[] args) {
        cars car1 = new cars("Toyota", "Corolla", 2020, "Red", "My Car", "Japan", "Sedan");
        System.out.println(car1.getBrand());
        System.out.println(car1.getModel());
        System.out.println(car1.getYear());
        System.out.println(car1.getColor());
        System.out.println(car1.getName());
        System.out.println(car1.getCountry());
        System.out.println(car1.getType());

        cars car2 = new cars("Honda", "Civic", 2021, "Blue", "My New Car", "Japan", "Sedan");
        System.out.println(car2.getBrand());
        System.out.println(car2.getModel());
        System.out.println(car2.getYear());
        System.out.println(car2.getColor());
        System.out.println(car2.getName());
        System.out.println(car2.getCountry());
        System.out.println(car2.getType());

        cars car3 = new cars("Ford", "Mustang", 2022, "Black", "My Sports Car", "USA", "Coupe");
        System.out.println(car3.getBrand());
        System.out.println(car3.getModel());
        System.out.println(car3.getYear());
        System.out.println(car3.getColor());
        System.out.println(car3.getName());
        System.out.println(car3.getCountry());
        System.out.println(car3.getType());

    }

}
