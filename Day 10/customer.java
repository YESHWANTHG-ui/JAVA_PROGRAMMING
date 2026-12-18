import java.util.Scanner;
public class customer{
    String name;
    int accno;
    String city;
    double balance;
    void display(){
        System.out.println("the name of the customer is "+ name);
        System.out.println("the account number is "+accno);
        System.out.println("the city of the customer is "+city);
        System.out.println("the balance of the customer is "+balance);
    }

    public static void main (String[] args){
        System.out.println("Enter the number of customers");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        customer[] s=new customer[n];
        for(int i=0;i<n;i++){
          s[i] = new customer();
          System.out.println("Enter the name :");
          s[i].name= sc.next();
          System.out.println("Enter the account :");
          s[i].accno=sc.nextInt();
          System.out.println("Enter the city :");
          s[i].city=sc.next();
          System.out.println("Enter the balance :");
          s[i].balance=sc.nextDouble();
          s[i].display();
        }
    }

}