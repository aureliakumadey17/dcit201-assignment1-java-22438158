//Name: Aurelia Kumadey
// ID: 22438158
// Question 2

public class VehicleTest {
     public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Vehicle("GR-1111-24", 30, 10.00),
            new Trotro("GR-2222-24", 15, 15.00, "Tema - Sowutom"),
            new Taxi("GR-3333-24", 8.00, true),
            new IntercityBus("GR-4444-24", 50, 20.00, "STC"),
            new VipBus("GR-5555-24", 45, 30.00, "VIP", true)
        };

        double km = 20;

        for (Vehicle vehicle : vehicles){
            System.out.println(vehicle.getDetails());
            System.out.println("Fare: GHS " + String.format("%.2f", vehicle.calculateFare(km)));
        }
    }
}
    

