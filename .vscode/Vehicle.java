class Vehicle {
    int model;
    String color;
    void start(){
        System.out.println("start");
    }
    void stop(){
        System.out.println("Stop");
    }
}
class Car extends Vehicle{
    int no_of_seats;
    String carName;
    double avg;
    void details(){
        System.out.println(model+" "+color+" "+no_of_seats+" "+carName+" "+avg);

    }
}
class ElectricCar extends Car{
    int battery;
    void charging(){
    System.out.println("Charging");
}
}
class Main8{
    public static void main(String[] args) {
        Car c1=new Car();
        c1.model=2020;
        c1.color="white";
        c1.no_of_seats=4;
        c1.carName="Venna";
    }
}
