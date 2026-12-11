public class prime {
    public static void main(String[] args){
        int n=7;
        int p=1;
        if (n>1){
            
         for(int i=2;i<=n-1;i++){
            if(n%i==0){
                p=0;
                break;
            }
        }
        if(p==1){
            System.out.println("Prime");
        }else{
            System.out.println("Not Prime");
        }
        }else if(n<0){
            System.out.println("Negative Value");
        }else{
            System.out.println("Not Prime");
        }
    }
    
    
}
