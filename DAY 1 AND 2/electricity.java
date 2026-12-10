import java.util.Scanner;
public class electricity {
    public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter the unit");
       int unit =sc.nextInt();
       if (unit<0){
          System.out.println("Invalid");
       }else if(unit<=100){
          System.out.println("BILL  "+unit*1.5);
       }else if(unit<=200){
          System.out.println("BILL  "+unit*2.5);
       }else if(unit<=300){
          System.out.println("BILL  "+unit*4);
       }else{
          System.out.println("BILL  " + unit*5);
       }
       sc.close();
    }
    
}
