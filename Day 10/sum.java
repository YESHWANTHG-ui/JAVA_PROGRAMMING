
public class sum{
    static int sumofdigits(int n){
        if (n==0){
            return 0;
        }else{
            return (n%10)+sumofdigits(n/10);
        }
    }
    public static void main(String[] args){
        int result=sumofdigits(7);
        System.out.println(result);
    }
}