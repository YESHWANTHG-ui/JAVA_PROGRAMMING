public class An {
    static void anime(){
        System.out.println("Welcome to Anime World");
    }
    void name(String nam){
        System.out.println("This is the World of "+ nam);
    }
    void mname(String mnam){
        System.out.println("The main character is"+mnam);
    }
    public static void main(String[] args){
        static_and_instace.anime();
        Anime a1=new Anime();
        a1.nam="Tokyo Revenges";
        a1.mnam="Mikey";
        a1.name();
        a1.mname();
    }
    
}
