public class methodoverloading {
    static int add(int a, int b) {
        return a + b;
    }

    static int add(int a, int b, int c) {
        return a + b + c;
    }

    static int add(double a, double b, double c) {
        double n = a + b + c;
        return (int) n;

    }

    public static void main(String[] args) {
        System.out.println(methodoverloading.add(2, 3));
        System.out.println(add(2, 3, 4));
        System.out.println(add(3.4, 4.2, 5.6));
    }
}