// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        Vehicle car = new Vehicle(); // create a vehicle object
        car.moveForward();
        car.moveReverse();

        //create child class object of type base class Vehicle
        Vehicle sportsCar = new SportsCar();
        Vehicle suvCar = new Suv();
        Vehicle hybridCar = new Hybrid();

        sportsCar.moveForward();
        sportsCar.moveReverse();

        suvCar.moveForward();
        suvCar.moveReverse();

        hybridCar.moveForward();
        hybridCar.moveReverse();
    }
}
