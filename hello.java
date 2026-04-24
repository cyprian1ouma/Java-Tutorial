// create a java progrma with main method that prints "Hello, World!" to the console

// public class hello {
//     public static void main(String[] args) {
//         System.out.println("Hello, World!");
//     }
// }
// create a java program with main method that prints "Hello, World!" to the console using a function
public class hello {

    public static void main(String[] args) {
        printHelloWorld();
        travel();
    }

    public static void printHelloWorld() {
        System.out.println("Hello, World!");
    }

    public static void travel() {
        int distance = 500;
        int speed = 150;
        double departuretime = 10.00;
        double arrivaltime = departuretime + (distance / (double) speed);

        double timetaken = arrivaltime - departuretime;
        String destination = "Nairobi Kenya";
        String origin = "New York USA";
        System.out.println("Time taken to travel from " + origin + " to " + destination + ": " + timetaken + " hours");
    }
}
