import java.util.Scanner;
public class testlarg3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the 3 numbers");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        if(a>b){
            if(a>c){
                System.out.println("a is largest ");
            }
        }
        else if(b>a){
            if(b>c){
                System.out.println("b is largest ");
            }
        }
        else{
            System.out.println("c is largest ");
        }
        sc.close();
        

    }
    
}
