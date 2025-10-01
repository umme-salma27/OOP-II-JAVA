package basicJava;
class Vehicles {
    public void detailsOfVehicle() {
        System.out.println("This is a generic class of vehicles");
    }
}

class Swift extends Vehicles {
    @Override
    public void detailsOfVehicle() {
        System.out.println("Its top speed is 200 km/h");
        System.out.println("Its engine capacity is 1200 cc");
    }
}

class HondaCity extends Vehicles {
    @Override
    public void detailsOfVehicle() {
        System.out.println("Its top speed is 300 km/h");
        System.out.println("Its engine capacity is 1800 cc");
    }
}


