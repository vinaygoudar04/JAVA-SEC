// Question 9: Write a Java program to find
// the factorial of a number.

class Factorial {
    public static void main(String[] args) {
        int number = 5;
        long factorial = 1;

        for (int i = 1; i <= number; i++) {
            factorial = factorial * i;
        }

        System.out.println("Number: " + number);
        System.out.println("Factorial = " + factorial);
    }
}
