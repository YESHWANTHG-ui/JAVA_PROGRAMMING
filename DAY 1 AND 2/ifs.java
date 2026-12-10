import java.util.Scanner;
public class ifs {
    public static void main(String[] args){
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter then CGPA");
        int CGPA=sc.nextInt();
        System.out.println("Enter then SGPA");
        int SGPA=sc.nextInt();
        if (CGPA>=8){
            if(SGPA>=8){
                System.out.println("You are eligible for Placement.");
            }else{
                  System.out.println("Sorry SGPA is low");
            }
        }else{
            System.out.println("NO Eligibility.");               
        }
        sc.close();
    }
}
