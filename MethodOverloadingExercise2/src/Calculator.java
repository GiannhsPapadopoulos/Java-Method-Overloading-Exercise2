

public class Calculator {


    // static methods
    public static int add(int a, int b) { // Signature method -> add(int , int) -> methodName and (number or type or seira of parameter)
        return a + b;
    }

    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    public static double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println(Calculator.add(90, 100));
        System.out.println(add(5, 10));
        System.out.println(add(1, 2, 90));
        System.out.println(add(15.5, 9.41));
    }
}


