// Question 6: Write a Java program to find
// the largest of two numbers.

class LargestNumber {
    public static void main(String[] args) {
        int a = 25;
        int b = 15;

        if (a > b) {
            System.out.println(a + " is the largest number");
        } else if (b > a) {
            System.out.println(b + " is the largest number");
        } else {
            System.out.println("Both numbers are equal");
        }
    }
}
