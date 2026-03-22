//to reverse a string using stringbuilder

public class String4 {

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("shylesh");
        sb.append(" pal");
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);
        System.out.println( sb.capacity());
    }

}
