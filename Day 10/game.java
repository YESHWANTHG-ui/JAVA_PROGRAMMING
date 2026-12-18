import java.util.Scanner;
import java.util.Random;
public class game {
    static void display(){
        System.out.println("Scissor=1");
        System.out.println("Rock=2");
        System.out.println("Paper=3");
    }
    static int  getcomputer(){
        Random random=new Random();
        int computer=random.nextInt(3)+1;
        System.out.println("Computer choice is "+computer);
        return computer;
    }
    void checkwinner(int u,int c){
        if(u==1&&c==3){
            System.out.println("User Win the game");

        }else if(u==2&&c==1){
            System.out.println("User Win the game");
        }else if(u==3&&c==2){
            System.out.println("User Win the game");
        }else if(c==1&&u==3){
            System.out.println("Computer Win the game");
        }else if(c==2&&u==1){
            System.out.println("Computer Win the game");
        }else if(c==3&&u==2){
            System.out.println("Computer Win the game");
        }else if(c==1&&u==1){
            System.out.println("Game Draw");
        }else if(c==2&&u==2){
            System.out.println("Game Draw");
        }else if(c==3&&u==3){
            System.out.println("Game Draw");
        }else{
            System.out.println("Enter the correct number from user 1-3");
        }

    }

     public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        display();
        System.out.println("Enter the choice by number:");
        game user=new game();
        int userno= sc.nextInt();
        int comp = getcomputer();
        user.checkwinner(userno,comp);
       sc.close();
     }
    
}
