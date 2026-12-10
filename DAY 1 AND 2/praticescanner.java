import java.util.Scanner;
public class praticescanner {
    public static void main(String[] args){
        Scanner o=new Scanner(System.in);
        System.out.println("ENTER YOUR FAVOURITE ANIME:");
        String name=o.nextLine();
        System.out.println(name);
        System.out.println("Enter the No of Members :");
        float mem=o.nextFloat();
        System.out.println(mem);
        System.out.println("WHEATHER THERE IS A GANG .");
        Boolean ans=o.nextBoolean();
        System.out.println(ans);
        o.close();
    }
}
