import java.util.*;
import java.io.*;
import java.time.LocalDateTime;

/*
 * Women Safety Alert System
 * Single-file Core Java project
 */

class User {
    private String name;
    private String phoneNumber;

    public User(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}

class EmergencyContact {
    private String name;
    private String phoneNumber;

    public EmergencyContact(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}

class LocationService {
    public String getCurrentLocation() {
        Random r = new Random();
        double lat = 20 + r.nextDouble() * 10;
        double lon = 70 + r.nextDouble() * 10;
        return "Latitude: " + lat + ", Longitude: " + lon;
    }
}

class FileUtil {
    private static final String FILE_NAME = "alerts_log.txt";

    public static void saveAlert(String message) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(message);
        } catch (IOException e) {
            System.out.println("Error saving alert to file.");
        }
    }
}

class AlertService {

    public void sendAlert(User user, List<EmergencyContact> contacts, String location) {

        String alertMessage =
                "\n🚨 EMERGENCY ALERT 🚨\n" +
                "Name: " + user.getName() + "\n" +
                "Phone: " + user.getPhoneNumber() + "\n" +
                "Location: " + location + "\n" +
                "Time: " + LocalDateTime.now() + "\n" +
                "-----------------------------\n";

        System.out.println(alertMessage);

        for (EmergencyContact contact : contacts) {
            System.out.println("Alert sent to: " +
                    contact.getName() + " (" + contact.getPhoneNumber() + ")");
        }

        FileUtil.saveAlert(alertMessage);
    }
}

public class WomenSafetySystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Women Safety Alert System ===");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your phone number: ");
        String phone = sc.nextLine();

        User user = new User(name, phone);

        List<EmergencyContact> contacts = new ArrayList<>();
        contacts.add(new EmergencyContact("Police", "100"));
        contacts.add(new EmergencyContact("Parent", "9876543210"));
        contacts.add(new EmergencyContact("Friend", "9123456789"));

        AlertService alertService = new AlertService();
        LocationService locationService = new LocationService();

        while (true) {
            System.out.println("\n1. Trigger Emergency Alert");
            System.out.println("2. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                String location = locationService.getCurrentLocation();
                alertService.sendAlert(user, contacts, location);
            } else {
                System.out.println("Stay Safe");
                break;
            }
        }

        sc.close();
    }
}

