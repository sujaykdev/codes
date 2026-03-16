public class DataTypes {

    public void boolType() {
        boolean isJavaFun = true;
        boolean isFishTasty = false;
        System.out.println("Is Java fun? " + isJavaFun);
        System.out.println("Is fish tasty? " + isFishTasty);
        System.out.println();
    }

    public void byteType() {
        byte age = 25;
        byte temperature = -10;
        System.out.println("Age: " + age);
        System.out.println("Temperature: " + temperature);
        System.out.println();
    }

    public void shortType() {
        short students = 1000;
        short temp = -200;
        System.out.println("Students: " + students);
        System.out.println("Temperature: " + temp);
        System.out.println();
    }

    public void intType() {
        int population = 2000000;
        int distance = 150000000;
        System.out.println("Population: " + population);
        System.out.println("Distance: " + distance);
        System.out.println();
    }

    public void longType() {
        long worldPopulation = 7800000000L;
        long lightYears = 9460730472580800L;
        System.out.println("World Population: " + worldPopulation);
        System.out.println("Light Years: " + lightYears);
        System.out.println();
    }

	public void floatType() {
        float pi = 3.14f;
        float gravity = 9.81f;
        System.out.println("Pi: " + pi);
        System.out.println("Gravity: " + gravity);
        System.out.println();
    }

    public void doubleType() {
        double pi = 3.141592653589793;
        double avogadro = 6.02214076e23;
        System.out.println("Pi: " + pi);
        System.out.println("Avogadro's Number: " + avogadro);
        System.out.println();
    }

    public void charType() {
        char grade = 'A';
        char symbol = '$';
        System.out.println("Grade: " + grade);
        System.out.println("Symbol: " + symbol);
        System.out.println();
    }

    public static void main(String[] args) {
	
		DataTypes obj = new DataTypes();
		
		obj.boolType();
		obj.byteType();
        obj.shortType();
        obj.intType();
        obj.longType();
        obj.floatType();
        obj.doubleType();
        obj.charType();
	}
}