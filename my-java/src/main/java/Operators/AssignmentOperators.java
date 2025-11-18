package Operators;

public class AssignmentOperators {
    static  int a = 10;
    static  int b = 20;
    static  int c = 30;

    public static void main(String[] args) {
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);

        a = b;
        System.out.println("a = b; a = " + a); //prints a = 20

        a += b;
        System.out.println("a += b; a = " + a); //prints a 40

        a -= b;
        System.out.println("a -= b; a = " + a); //prints a = 20

        a *= b;
        System.out.println("a *= b; a = " + a);

        a /= b;
        System.out.println("a /= b; a = " + a);

        a %= b;
        System.out.println("a %= b; a = " + a);

        a |= b;
        System.out.println("a |= b; a = " + a);

        a &= b;
        System.out.println("a &= b; a = " + a);

        a ^= b;
        System.out.println("a ^= b; a = " + a);

        a >>= b;
        System.out.println("a >>= b; a = " + a);

        a <<= b;
        System.out.println("a <<= b; a = " + a);

        a >>>= b;
        System.out.println("a >>>= b; a = " + a);
    }
}
