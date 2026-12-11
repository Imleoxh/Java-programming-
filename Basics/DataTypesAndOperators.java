public class DataTypesAndOperators {
    public static void main(String[] args) {

        // Data Types
        int a = 10;
        double b = 5.5;
        char grade = 'A';
        boolean isJavaEasy = true;
        String name = "Somenath";

        System.out.println("Name: " + name);
        System.out.println("Integer: " + a);
        System.out.println("Double: " + b);
        System.out.println("Character: " + grade);
        System.out.println("Boolean: " + isJavaEasy);

        // Arithmetic Operators
        System.out.println("\nArithmetic Operators:");
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % 3));

        // Relational Operators
        System.out.println("\nRelational Operators:");
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a == b: " + (a == b));

        // Logical Operators
        System.out.println("\nLogical Operators:");
        System.out.println("AND: " + (a > 5 && b < 10));
        System.out.println("OR: " + (a < 5 || b > 2));
        System.out.println("NOT: " + !(a > b));
    }
}