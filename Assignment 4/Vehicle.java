public class Vehicle {
    double mileage;
    double price;

    Vehicle(double mileage, double price){
        this.mileage = mileage;
        this.price = price;
    }

    public static void main(String[] args) {
        Audi audi = new Audi("A3", 2000000, 3, 5, "diesel", 13.5, 2500000);
        Ford ford = new Ford("Mustang", 1000000, 5, 2, "petrol", 15, 1800000);
        Bajaj bajaj = new Bajaj("pulsar", 1, 5, "liquid", "alloy", 9.5, 48.2, 110000);
        Tvs tvs = new Tvs("Apache", 2, 6, "air", "alloy", 12.5, 50.7, 150000);

        audi.displayInfo();
        ford.displayInfo();
        bajaj.displayInfo();
        tvs.displayInfo();
    }
}

class Car extends Vehicle {
    double ownershipCost;
    int warranty;
    int seatingCapacity;
    String fuelType;

    public Car(double ownershipCost, int warranty, int seatingCapacity, String fuelType, double mileage, double price) {
        super(mileage,price);
        this.ownershipCost = ownershipCost;
        this.warranty = warranty;
        this.seatingCapacity = seatingCapacity;
        this.fuelType = fuelType;
    }
}

class Bike extends Vehicle {
    int cylinders;
    int gears;
    String coolingType;
    String wheelType;
    double fuelTankSize;

    public Bike(int cylinders, int gears, String coolingType, String wheelType, double fuelTankSize, double mileage, double price) {
        super(mileage, price);
        this.cylinders = cylinders;
        this.gears = gears;
        this.coolingType = coolingType;
        this.wheelType = wheelType;
        this.fuelTankSize = fuelTankSize; 
    }
}

class Audi extends Car {
    String model;

    public Audi(String model,double ownershipCost, int warranty, int seatingCapacity, String fuelType, double mileage, double price){
        super(ownershipCost,warranty,seatingCapacity,fuelType,mileage,price);
        this.model = model;
    }

    public void displayInfo(){
        System.out.println("********** Audi **********");
        System.out.println("Model : " + this.model);
        System.out.println("Ownership Cost : " + this.ownershipCost);
        System.out.println("Warranty : " + this.warranty);
        System.out.println("Seating Capacity : " + this.seatingCapacity);
        System.out.println("Fuel Type : " + this.fuelType);
        System.out.println("Mileage : " + this.mileage + " KM");
        System.out.println("Price : Rs." + this.price);
        System.out.println("\n");
    }
}

class Ford extends Car {
    String model;

    public Ford(String model,double ownershipCost, int warranty, int seatingCapacity, String fuelType, double mileage, double price){
        super(ownershipCost,warranty,seatingCapacity,fuelType,mileage,price);
        this.model = model;
    }

    public void displayInfo(){
        System.out.println("********** Ford **********");
        System.out.println("Model : " + this.model);
        System.out.println("Ownership Cost : " + this.ownershipCost);
        System.out.println("Warranty : " + this.warranty);
        System.out.println("Seating Capacity : " + this.seatingCapacity);
        System.out.println("Fuel Type : " + this.fuelType);
        System.out.println("Mileage : " + this.mileage + " KM");
        System.out.println("Price : Rs." + this.price);
        System.out.println("\n");
    }

}

class Bajaj extends Bike {
    String make;

    public Bajaj(String make, int cylinders, int gears, String coolingType, String wheelType, double fuelTankSize, double mileage, double price) {
        super(cylinders, gears, coolingType, wheelType, fuelTankSize, mileage,price);
        this.make = make;
    }

    public void displayInfo(){
        System.out.println("********** Bajaj **********");
        System.out.println("Make : " + this.make);
        System.out.println("Cylinders Count : " + this.cylinders);
        System.out.println("Number of Gears : " + this.gears);
        System.out.println("Cooling Type : " + this.coolingType + " Cooled");
        System.out.println("Wheel Type : " + this.wheelType);
        System.out.println("Fuel Tank Size : " + this.fuelTankSize + " Litre");
        System.out.println("Mileage : " + this.mileage + " KM");
        System.out.println("Price : Rs." + this.price);
        System.out.println("\n");
    }
}

class Tvs extends Bike {
    String make;

    public Tvs(String make, int cylinders, int gears, String coolingType, String wheelType, double fuelTankSize, double mileage, double price) {
        super(cylinders, gears, coolingType, wheelType, fuelTankSize, mileage,price);
        this.make = make;
    }

    public void displayInfo(){
        System.out.println("********** TVS **********");
        System.out.println("Make : " + this.make);
        System.out.println("Cylinders Count : " + this.cylinders);
        System.out.println("Number of Gears : " + this.gears);
        System.out.println("Cooling Type : " + this.coolingType + " Cooled");
        System.out.println("Wheel Type : " + this.wheelType);
        System.out.println("Fuel Tank Size : " + this.fuelTankSize + " Litre");
        System.out.println("Mileage : " + this.mileage + " KM");
        System.out.println("Price : Rs." + this.price);
        System.out.println("\n");
    }
}

