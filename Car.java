interface Vehicle {
    void startEngine();
    void throttle();
    void brake();
    void turnOnHeadLamp();
    void turnOffHeadLamp();
}

public class Car implements Vehicle {
    private String color;
    private String noPlate;
    private double width;
    private double height;
    private String brand;

    public Car() {
        this.color = "Blue Doubt";
        this.noPlate = "T 1234 QJ";
        this.width = 1.8;   
        this.height = 1.5;  
        this.brand = "McLaren";
    }

    public Car(String color, String noPlate, double width, double height, String brand) {
        this.color = color;
        this.noPlate = noPlate;
        this.width = width;
        this.height = height;
        this.brand = brand;
    }

    public void displayInfo() {
        System.out.println("Brand   : " + brand);
        System.out.println("Color   : " + color);
        System.out.println("NoPlate : " + noPlate);
        System.out.println("Width   : " + width + " m");
        System.out.println("Height  : " + height + " m");
    }

    @Override
    public void startEngine() {
        System.out.println("Mesin mobil menyala");
    }

    @Override
    public void throttle() {
        System.out.println("Mobil dipercepat");
    }

    @Override
    public void brake() {
        System.out.println("Mobil mengerem");
    }

    @Override
    public void turnOnHeadLamp() {
        System.out.println("Lampu depan menyala");
    }

    @Override
    public void turnOffHeadLamp() {
        System.out.println("Lampu depan mati");
    }

    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.displayInfo();
        myCar.startEngine();
        myCar.throttle();
        myCar.brake();
        myCar.turnOnHeadLamp();
        myCar.turnOffHeadLamp();
    }
}
