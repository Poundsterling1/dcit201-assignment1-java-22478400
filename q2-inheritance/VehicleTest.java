// Name: Hafiz Abdul Rahman | Student ID: 22478400 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 3.00, "Madina - Legon"),
            new Taxi("GT-5678-23", 5.00, true),
            new Taxi("GW-2468-22", 5.00, false),
            new IntercityBus("AS-9012-25", 45, 20.00, "STC"),
            new VipBus("GE-3456-26", 30, 20.00, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}
