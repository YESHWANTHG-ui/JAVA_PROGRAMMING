public class stringBuffer{
    public static void main(String[] args){
        StringBuilder sc=new StringBuilder("azxxzy");
        for(int i=0;i<sc.length();i++){
            for(int j=1;j<sc.length();j++){
                if(sc.charAt(i)==sc.charAt(j)){
                    sc.delete(i,j);
                }
            }
        }
        System.out.println(sc);
    }

    
}
