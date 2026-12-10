import java.util.Scanner;
public class testpurchase {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the amount");
        int amount=sc.nextInt();
        double p=amount*0.2;
        double r=amount*0.1;
        double pr=amount*0.05;
        if(amount >= 5000){
            System.out.println("Enter the  membership");
            String mem= sc.next();
            if("Premium".equals(mem)){
                double d = amount-p;
                System.out.println("Amount is "+ d);  
           }else{
                double df=amount-r;
                System.out.println("Amount is "+ df); 
           }
        }else if(amount>=2000 && amount<5000){
            double dfr=amount-pr;
            System.out.println("Amount is "+ dfr);
        }
    }
}
