public class casting {
    public static void main(String[] args) {
        byte a = 10;
        short b = a; // Widening casting
        System.out.println(b);
        double c = 3659.326356969;
        int d =  (int)c; // Narrowing casting
        System.out.println(d);
    }
}
