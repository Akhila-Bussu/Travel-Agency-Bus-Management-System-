package bus_app_project;
import java.util.List;
import java.util.Scanner;

public class BusService {
public static Bus createBusFromInput(Scanner sc) {
System.out.println("Enter Bus Brand Name:");
String brandName = sc.next();
System.out.println("Enter Travel Agency Name:");
String travelAgency = sc.next();
System.out.println("Enter Bus Type:");
String busType = sc.next();
System.out.println("Enter Average Speed (KMPH):");
double avgSpeed = sc.nextDouble();
System.out.println("Enter Total Distance (KMS):");
int totalDistance = sc.nextInt();

// Validation methods will prompt until valid
return new Bus(brandName, travelAgency, busType, avgSpeed, totalDistance);
}

public static void displayAllBusDetails(List<Bus> list) {
if (list.isEmpty()) {
System.out.println("No buses available.");
return;
}
for (Bus b : list) {
System.out.println(b);
}
}

public static Bus removeBusByNumber(List<Bus> list, String busNumber) {
for (int i = 0; i < list.size(); i++) {
Bus bus = list.get(i);
if (busNumber.equals(bus.getBusNumber())) {
list.remove(i);
return bus;
}
}
return null;
}

public static boolean updateBusByNumber(List<Bus> list, String busNumber, Scanner sc) {
for (int i = 0; i < list.size(); i++) {
Bus bus = list.get(i);
if (busNumber.equals(bus.getBusNumber())) {
System.out.println("Updating bus: " + busNumber);
System.out.println("Enter new average speed (KMPH):");
double newSpeed = sc.nextDouble();
newSpeed = BusValidation.checkAverageSpeed(newSpeed);
System.out.println("Enter new total distance (KMS):");
int newDist = sc.nextInt();
newDist = BusValidation.checkTotalDistance(newDist);

// Since fields are private and no setters exist, create a new Bus object to replace
Bus updated = new Bus(bus.getBrandName(), bus.getTravelAgency(), bus.getBusType(), newSpeed, newDist);
list.set(i, updated);
return true;
}
}
return false;
}
}
