package String;

import io.cucumber.java.ar.اذاً;

public class BasicString {
    public static void main(String[] args) {
        String s = new String("Hrishi");
        s.concat("Darade");
        System.out.println(s);

        /*
        it will print the Hrishi cause the String is Immutable when we perform some operation on the
        string it creates new object in the string pool here s.concat has value but their is no ref
        so it will be garbage collection
         */


        StringBuffer sb = new StringBuffer("Hrishi");
        sb.append("darade");
        System.out.println(sb);

        /*
        it will print the Hrishi darade cause the StringBuffer is mutable
        so it will append the value to the existing object in the memory

         */




        String s1 = new String("Hrishi");
        String s2 = "Hrishi";
        System.out.println(s1 == s2);              // false // == operator compares the reference of the object
        System.out.println(s1.equals(s2));         // true  // equals method compares the value of the object


        StringBuilder sb1 = new StringBuilder("Hrishi");
        StringBuilder sb2 = new StringBuilder("Hrishi");

        System.out.println(sb1 == sb2);              // false // == operator compares the reference of the object
        System.out.println("true yetay ka :"+sb1.equals(sb2));

        /*
        in the Object class equals method is defined as == operator so it will compare the reference of the object

        in the String class equals method is overridden for comparing the content of the object

        but in the StringBuffer class equals method is not overridden so it will compare the reference of the object
         */


        char[] c ={'a','b','c','c'};
        String c1 = new String(c);

        System.out.println(c1);

        byte[] b = {97,98,99,100};
        String b1 = new String(b);
        System.out.println(b1);


    }
}
