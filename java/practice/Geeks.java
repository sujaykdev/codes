class Car {
	// class
    String model;
    int year;

    Car(String model, int year) {
        this.model = model;
        this.year = year;
    }

    void display() {
        System.out.println(model + " " + year);
    }
}


public class Geeks {
    public static void main(String[] args) {
        Car myCar1 = new Car("Toyota", 2020);   // object
        myCar1.display(); 
		
		Car myCar2 = new Car("Honda", 2021);
        System.out.println("Model: " + myCar2.model);
        System.out.println("Year: " + myCar2.year);
    }
}