public class initialarray {
    public static void main(String[] args){
        int[] a={64,78,96};
        System.out.println("Method 1");
        for(int i=0;i<a.length;i++){
            System.out.println(a[i]);
        }
        // Method 2
        int[] b = new int[3];
        b[0]=98;
        b[1]=96;
        b[2]=86;
        System.out.println("Method 2");
        for (int i=0;i<b.length;i++){
            System.out.println(b[i]);
        }
    
}
}
