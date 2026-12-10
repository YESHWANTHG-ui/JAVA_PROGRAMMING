import java.util.Scanner;
public class test_citizen {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the age");
        int age =sc.nextInt();
        System.out.println("Enter the Country");
        String c=sc.next();
        if(age>=18 && "India".equals(c)){
            System.out.println("Eligible for voting ");
        }else{
            System.out.println("Not Eligible for voting");
        }
        sc.close();
        
    }
    
}
