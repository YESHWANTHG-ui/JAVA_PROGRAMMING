public class Student {
    String name;
    String roll;
    int mark;
    void Instance(){
        System.out.println("Name:"+ name );
        System.out.println("Roll no:"+roll);
        System.out.println("mark"+mark);
    }
    public static void main(String [] args){
        Student s1=new Student();
        s1.name="Mikey";
        s1.roll="784849338";
        s1.mark=98;                                           
        s1.Instance();
    }
    
}
