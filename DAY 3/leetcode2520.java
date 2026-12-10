public class leetcode2520 {
    public static void main (String[] args){
        int original=1248;
        int count=0;
        int n=1248;
        while(n!=0){
            int l=n%10;
            if(original%l==0){
                count++;
            }
            n=n/10;
        }
        System.out.println(count);
    }
    
}
