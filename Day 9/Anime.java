public class Anime {
    static void anime(){
        System.out.println("Welcome to Anime World");
    }
    void name(){
        System.out.println("This is the World of 🌍 "+ nam);
    }
    void mname(){
        System.out.println("The main character is"+mnam);
    }
    String nam;
    String mnam;
    public static void main(String[] args){        
        Anime.anime();
        Anime a1=new Anime();
        a1.nam="Tokyo Revenges";
        a1.mnam=" Mikey";
        a1.name();
        a1.mname();
    }
}
