package String;

public class AllAboutStringBuffer {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer();


        System.out.println(sb.capacity()); // 16 (default capacity)

        sb.append("abcdefghijklmnop");
        System.out.println(sb.capacity()); // 16

        sb.append("q");
        System.out.println(sb.capacity()); // 34    new capacity = (current capacity+1) * 2

        StringBuffer sb1 = new StringBuffer("durga");
        System.out.println(sb1.capacity()); //21     capacity = s.length + initial capacity(16)

        sb.ensureCapacity(1000);
        System.out.println(sb.capacity());

        sb.trimToSize();
        System.out.println(sb.capacity());
    }
}
