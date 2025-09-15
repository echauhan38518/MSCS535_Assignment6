public class Vehicle {
    private String model;
    private String make;
    private String color;

    public void moveForward() {
        System.out.println("Vehicle is on drive mode. ");
    }
    public void moveReverse() {
        System.out.println("Vehicle is now on reverse mode.");
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
