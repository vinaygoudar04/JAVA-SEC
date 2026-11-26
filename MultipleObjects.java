// Question 12: Write a Java program to create
// multiple objects.

class MultipleObjects {
    int x;

    public static void main(String[] args) {
        MultipleObjects obj1 = new MultipleObjects();
        MultipleObjects obj2 = new MultipleObjects();
        MultipleObjects obj3 = new MultipleObjects();

        obj1.x = 10;
        obj2.x = 20;
        obj3.x = 30;

        System.out.println("Object 1 value: " + obj1.x);
        System.out.println("Object 2 value: " + obj2.x);
        System.out.println("Object 3 value: " + obj3.x);
    }
}
