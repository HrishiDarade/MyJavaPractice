package String;

import java.util.Arrays;
import java.util.stream.Stream;

public class ReverseTheString {
    public static void main(String[] args) {
        String s = "Hrishi";
        System.out.println("Original string: " + s);

        reversedUsingEmptyString(s);

        reverseUsingCharArray(s);
        System.out.println();
        reverseUsingStringBuilder(s);
        reverseUsingStringBuffer(s);
        System.out.println(recursiveReverse(s));
        System.out.println(reverseUsingStreams(s));
        reverseByTwoPointer(s);

        ReverseTheString reverseTheString = new ReverseTheString();
        reverseTheString.palindrome1();

        reverseTheString.palindrome2();

    }

    static void reversedUsingEmptyString(String s){
        String reversed = "";

        for(int i = s.length()-1; i>=0; i--){
            reversed += s.charAt(i);
        }
        System.out.println("Reversed using String: "+reversed);
    }



    static void reverseUsingCharArray(String s) {
        char[] strArr = s.toCharArray();
        for(int i = strArr.length-1; i>=0; i--){
            System.out.print(strArr[i]);
        }
    }

    static void reverseUsingStringBuilder(String s) {
        StringBuilder sb = new StringBuilder(s);
        System.out.println(sb.reverse().toString());
    }

    static void reverseUsingStringBuffer(String s) {
        StringBuffer sb = new StringBuffer(s);
        System.out.println(sb.reverse().toString());
    }


    static String recursiveReverse(String s){
        if(s.length()==0){
            return s;
        }
        else {
            return recursiveReverse(s.substring(1)) + s.charAt(0);
        }
    }

    static String reverseUsingStreams(String s){
        return Stream.of(s)
                .map(str -> new StringBuilder(str).reverse())
                .findFirst()
                .get()
                .toString();
    }

    static void reverseByTwoPointer(String s){
        char[] ch = s.toCharArray();

        int start = 0;
        int end = ch.length-1;

        while(start < end){
            char temp = ch[start];
            ch[start] = ch[end];
            ch[end] = temp;

            start++;
            end--;


        }
        System.out.println(new String(ch));

    }

    public void palindrome1(){
        String input = "madam";
        String reversed = "";

        for(int i = input.length()-1; i>=0; i--){
            reversed += input.charAt(i);
        }
        System.out.println("Reversed :" + reversed);

        if(input.equals(reversed)){
            System.out.println("Palindrome");
        }
        else {
            System.out.println("Not a palindrome");
        }

    }

    public void palindrome2(){
        String s = "new";
        String reversed = new StringBuffer(s).reverse().toString();

        System.out.println("Reversed : "+reversed);

        if(s.equals(reversed)){
            System.out.println("Palindrome");
        }
        else {
            System.out.println("not palindrome");
        }
    }




}
