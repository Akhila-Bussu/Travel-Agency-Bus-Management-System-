package bus_app_project;
import java.util.Scanner;
public class BusValidation {
private static final Scanner sc = new Scanner(System.in);

public static String checkBrandName(String brandName) {
while (!(brandName.equals("tata") || brandName.equals("bharat-benz") || brandName.equals("ashoka"))) {
System.out.println("Invalid Brand. Re-enter (tata, bharat-benz, ashoka):");
brandName = sc.next();
}
return brandName;
}

public static String checkTravelAgency(String travelAgency) {
while (!(travelAgency.equals("sri-krishna-travels") || travelAgency.equals("jabbar-travels") || travelAgency.equals("vrl-travels"))) {
System.out.println("Invalid Travel Agency. Re-enter (sri-krishna-travels, jabbar-travels, vrl-travels):");
travelAgency = sc.next();
}
return travelAgency;
}

public static String checkBusType(String busType) {
while (!(busType.equals("sleeper") || busType.equals("semi-sleeper") || busType.equals("dual"))) {
System.out.println("Invalid Bus Type. Re-enter (sleeper, semi-sleeper, dual):");
busType = sc.next();
}
return busType;
}

public static double checkAverageSpeed(double speed) {
while (!(speed >= 70.0 && speed <= 120.0)) {
System.out.println("Invalid average speed. Re-enter (70.0 - 120.0):");
speed = sc.nextDouble();
}
return speed;
}

public static int checkTotalDistance(int distance) {
while (!(distance >= 400 && distance <= 800)) {
System.out.println("Invalid total distance. Re-enter (400 - 800):");
distance = sc.nextInt();
}
return distance;
}
}
