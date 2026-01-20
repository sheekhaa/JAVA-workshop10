package rmiworkshop;

import java.rmi.Naming;

public class RMIClient {

    public static void main(String[] args) {
        try {
            RMIServices service =
                (RMIServices) Naming.lookup("rmi://localhost/RMIServices");

            System.out.println("Date & Time:");
            System.out.println(service.getDateTime());

            System.out.println("\nCalculator:");
            System.out.println("Add: " + service.add(10, 5));
            System.out.println("Subtract: " + service.subtract(10, 5));
            System.out.println("Multiply: " + service.multiply(10, 5));
            System.out.println("Divide: " + service.divide(10, 5));

            System.out.println("\nStudent Info:");
            System.out.println(service.getStudentInfo(101));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
