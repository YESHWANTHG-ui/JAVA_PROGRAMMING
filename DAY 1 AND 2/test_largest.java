import java.util.Scanner;
public class test_largest {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a value");
        int a = sc.nextInt();
        System.out.println("Enter b value");
        int b = sc.nextInt();
        if(a>b){
            System.out.println("a is largest");
        }else if (a==b){
            System.out.println("Both are equal.");
        }else{
            System.out.println("b is largest");
        }
        sc.close();
        

    }
}
