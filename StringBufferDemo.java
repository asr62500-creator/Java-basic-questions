public class StringBufferDemo {
    public static void main(String[] args)
    {
        StringBuffer sb = new StringBuffer("Java");

        sb.append(" Programming");
        System.out.println("After append: " + sb);

        sb.insert(4, " Language");
        System.out.println("After insert: " + sb);

        sb.delete(4, 13);
        System.out.println("After delete: " + sb);

        sb.reverse();
        System.out.println("After reverse: " + sb);
    }
}