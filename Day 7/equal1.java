public class equal1{
    public static void main(String[] args){
        String s1="Java";
        String s2="ABC";
        String s3="Java";
        String s4=new String("JAva");
        String s6=new String("Python");
        System.out.println(s1==s2);
        System.out.println(s1==s4);
        System.out.println(s1.equals(s4));
        System.out.println(s1.equals(s6));
        System.out.println(s1.equalsIgnoreCase(s4));


    }
    
}
