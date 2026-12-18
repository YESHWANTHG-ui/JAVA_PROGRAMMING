public class constructor {
    String name;
    int age;
    constructor(String n,int a){
      name=n;
      age=a;
    }

    void display(){
        System.out.println("Student Name : " + name);
        System.out.println("Student Age : " + age);
    }
    public static void main(String[] args){
        constructor s1 = new constructor("Mikey",23);
        constructor s2 = new constructor("KING",18);
        s1.display();
        s2.display();
    }    
}
