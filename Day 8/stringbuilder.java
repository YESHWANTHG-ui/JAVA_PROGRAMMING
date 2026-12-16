public class stringbuilder {
    public static void main(String[] args) {
        StringBuilder sb=new StringBuilder("Hello");
       sb.append("World");
        System.out.println(sb);

        sb.insert(2, "xx");
        System.out.println(sb);
        sb.delete(0, 4);
        System.out.println(sb);
        sb.deleteCharAt(2);
        System.out.println(sb);
        sb.replace(1, 4, "hello");
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);
        System.out.println(sb.charAt(1));
        System.out.println(sb.length());
        System.out.println(sb.capacity());
        sb.setCharAt(2, 'o');
        System.out.println(sb);
    }
}   
      