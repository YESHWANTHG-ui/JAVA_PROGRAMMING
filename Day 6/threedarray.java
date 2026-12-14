    import java.util.Scanner;
public class threedarray {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the block");
        System.out.println("Enter the rows");
        System.out.println("Enter the column");
        int r=sc.nextInt();
        int c=sc.nextInt();
        int d=sc.nextInt();
        int[][][] arr=new int[r][c][d];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                for(int k=0;k<d;k++){
                    arr[i][j][k]=sc.nextInt();
                }
                System.out.println();
            }
            System.out.println();
        }
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                for(int k=0;k<d;k++){
                    System.out.print(arr[i][j][k] +  "  ");
                }
                System.out.println();
            }
            System.out.println();
        }
        sc.close();
    }
    
}
