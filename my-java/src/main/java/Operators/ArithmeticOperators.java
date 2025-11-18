package Operators;

public class ArithmeticOperators {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int c = 5;
        System.out.println("a = " +a);
        System.out.println("b = " +b);
        System.out.println("c = " +c);

        a = b + c;
        System.out.println("a = b + c; a = " +a);

        a = a - b;
        System.out.println("a = a - b; a = " +a);

        a = b * c;
        System.out.println("a = b * c; a = " +a);

        a = b / c;
        System.out.println("a = b / c; a = " +a);

        a = b % c ;
        System.out.println("a = b % c; a = " +a);

    }
}
