
class person {

    private String name;
    private int age;

    public person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}

class encapsulations {

    public static void main(String[] args) {
        person p = new person("Cyprian", 25);
        System.out.println(p.getName());
        System.out.println(p.getAge());
        p.setName("Ouma");
        p.setAge(30);
        System.out.println(p.getName());
        System.out.println(p.getAge());

    }
}
