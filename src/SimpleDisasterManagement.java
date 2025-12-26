import java.util.*;

public class SimpleDisasterManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> disasters = new ArrayList<>();

        while (true) {
            System.out.println("\n1. Report Disaster");
            System.out.println("2. View Disasters");
            System.out.println("3. Alert Team");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine(); // consume newline

            if (ch == 1) {
                System.out.print("Type: ");
                String type = sc.nextLine();
                System.out.print("Location: ");
                String loc = sc.nextLine();
                String d = type + " at " + loc;
                disasters.add(d);
                System.out.println("✅ Reported " + d);
            } 
            else if (ch == 2) {
                if (disasters.isEmpty()) 
                    System.out.println("No disasters yet.");
                else 
                    disasters.forEach(System.out::println);
            } 
            else if (ch == 3) {
                System.out.print("Enter disaster type to alert: ");
                String type = sc.nextLine();
                boolean found = false;

                for (String d : disasters) {
                    if (d.toLowerCase().contains(type.toLowerCase())) {
                        System.out.println("🚨 Alert team for " + d);
                        found = true;
                    }
                }

                if (!found) System.out.println("No " + type + " disasters found.");
            } 
            else if (ch == 4) {
                System.out.println("Exiting... Stay safe!");
                break;
            } 
            else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
