package basicJava;

public class MainClass {
    public static void main(String[] args) {
        
        Vehicles vehicles = new Swift();
        vehicles.detailsOfVehicle();

        System.out.println("--------------------------");
        
        vehicles = new HondaCity();
        vehicles.detailsOfVehicle();
    }
}

