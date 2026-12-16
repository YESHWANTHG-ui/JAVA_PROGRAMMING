public class function1{
    static int add(int a, int b){
        int sum=a+b;
        return sum;
    }
    public static void main(String[] args){
        int a=add(1,2);
        int b=add(5,9);
        System.out.println("The sum is "+ a);
        System.out.println("The sum is "+ b);
    }
}