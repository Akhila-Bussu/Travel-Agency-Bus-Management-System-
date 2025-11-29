package bus_app_project;
import java.util.Objects;

public class Bus {
private static int number = 1001;
private String busNumber;
private String brandName;
private String travelAgency;
private String busType;
private double averageSpeed;
private int totalDistance;

public Bus(String brandName, String travelAgency, String busType, double averageSpeed, int totalDistance) {
this.brandName = BusValidation.checkBrandName(brandName);
this.travelAgency = BusValidation.checkTravelAgency(travelAgency);
this.busType = BusValidation.checkBusType(busType);
this.averageSpeed = BusValidation.checkAverageSpeed(averageSpeed);
this.totalDistance = BusValidation.checkTotalDistance(totalDistance);
this.busNumber = generateBusNumber();
}

private String generateBusNumber() {
StringBuilder busNum = new StringBuilder();
  
// First two characters: travel agency first two chars to uppercase (if available)
if (travelAgency.length() >= 2) {
busNum.append(Character.toUpperCase(travelAgency.charAt(0)));
busNum.append(Character.toUpperCase(travelAgency.charAt(1)));
} else {
busNum.append("TA");
}
busNum.append(number++);
  
// Last two chars: last two chars of brandName to uppercase (if available)
if (brandName.length() >= 2) {
int len = brandName.length();
busNum.append(Character.toUpperCase(brandName.charAt(len - 2)));
busNum.append(Character.toUpperCase(brandName.charAt(len - 1)));
} else {
busNum.append("BN");
}
return busNum.toString();
}
public double findTime() {
// returns time in minutes
double timeInHr = totalDistance / averageSpeed;
return timeInHr * 60.0;
}
  
@Override
public String toString() {
return "Bus[" + busNumber + "] - Brand: " + brandName +
", Agency: " + travelAgency +
", Type: " + busType +
", AvgSpeed: " + averageSpeed + " KMPH" +
", Distance: " + totalDistance + " KMS";
}
  
@Override
public boolean equals(Object obj) {
if (this == obj) return true;
if (!(obj instanceof Bus)) return false;
Bus other = (Bus) obj;
return Objects.equals(travelAgency, other.travelAgency) && Objects.equals(busType, other.busType);
}
  
@Override
public int hashCode() {
return Objects.hash(busNumber);
}
  
// Getters
public String getBrandName() { return brandName; }
public String getTravelAgency() { return travelAgency; }
public String getBusType() { return busType; }
public double getAverageSpeed() { return averageSpeed; }
public int getTotalDistance() { return totalDistance; }
public String getBusNumber() { return busNumber; }
}
