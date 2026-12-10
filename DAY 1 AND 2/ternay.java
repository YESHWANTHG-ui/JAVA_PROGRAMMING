import java.util.Scanner;
public class ternay{ 
    public static void main(String[] arg){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the mark");
        int mark=sc.nextInt();
        String result=(mark>=35)?"Pass":"False";
        System.out.println(result);
        System.out.println("Enter the number");
        int n=sc.nextInt();
        String resul=(n%2==0)?"EVEN":"ODD";
        System.out.println(resul);
    }
    
}
