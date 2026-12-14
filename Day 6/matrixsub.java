import java.util.Scanner;
public class matrixsub{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the row : ");
        int r=sc.nextInt();
        System.out.println("Enter the column : ");
        int c=sc.nextInt();
        int[][] a= new int[r][c];
        int[][] b= new int[r][c];
        int[][] C= new int[r][c];
        System.out.println("Enter First Matrix : ");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                a[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter Second Matrix : ");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                b[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                C[i][j]=a[i][j]-b[i][j];
            }
        }
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(C[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();
        


    }


}