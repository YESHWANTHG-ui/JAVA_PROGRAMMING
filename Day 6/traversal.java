import java.util.Scanner;
public class traversal {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the row");
        int r=sc.nextInt();
        System.out.println("Enter the column");
        int c=sc.nextInt();
        int[][] arr=new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        int[][] trans= new int[c][r];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                trans[j][i]=arr[i][j];
            }
        }
         for(int i=0;i<c;i++){
            for(int j=0;j<r;j++){
                System.out.print(trans[i][j] + "  ");
            }
            System.out.println();
        }
    }
    
}
