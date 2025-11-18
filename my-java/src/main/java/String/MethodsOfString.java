package String;

public class MethodsOfString {
    public static void main(String[] args) {
        String s = "Hrishi";

        System.out.println(s); // Hrishi

        System.out.println(s.length()); // 6


        System.out.println(s.charAt(0)); // H
        System.out.println(s.charAt(5)); // i
       // System.out.println(s.charAt(6)); // throws StringIndexOutOfBoundsException


        String a = s.concat("Darade");
        System.out.println(a); // HrishiDarade

        String S = "HRISHI";
        System.out.println(s.equals(S)); // false

        System.out.println(s.equalsIgnoreCase(S)); // true

        System.out.println(s.isBlank()); // false
        System.out.println(s.isEmpty()); // false
        System.out.println("".isEmpty()); // true

       String s1 = "abababa";
        System.out.println(s.replace('a','b')); // bbbbbb

        System.out.println(s.substring(2)); // ishi from index 2 to end
        System.out.println(s.substring(2,4)); // is from index 2 to 4

        System.out.println(s.indexOf('i')); // 2
        System.out.println(s.lastIndexOf('i')); // 5

        System.out.println(s.toLowerCase()); // hrishi
        System.out.println(s.toUpperCase()); // HRISHI


        String s2 = "  Hrishi  ";

        System.out.println(s2.trim()); // Hrishi
        System.out.println(s2.trim().length());

        System.out.println(s2.startsWith("  ")); // true
        System.out.println(s2.endsWith("  ")); // true


        String s3 = "Hrishi Darade";
        System.out.println(s3.length());
        System.out.println(s3.trim().length());


        String b1 = new String("hrishi");
        String b2 = b1.toLowerCase();
        System.out.println(b1 == b2); // true

        String b3 = b1.toUpperCase();
        System.out.println(b1 == b3); // false



        String z1 = "durga";
        String z2 = z1.toString();     //no change in the object so it will return the same object reference
        String z3 = z1.toLowerCase();   //no change in the object so it will return the same object reference
        String z4 = z1.toUpperCase();   //change in the object so it will return the new object reference

        System.out.println(z1 == z2); // true
        System.out.println(z1 == z3); // true
        System.out.println(z1 == z4); // false



        // String to char array
        String s4 = "Hrishi";
        char[] ch = s4.toCharArray();
        for(char c: ch){
            System.out.println(c);
        }


        // String to byte array
        String s5 = "Hrishi";
        byte[] b = s5.getBytes();
        for(byte b4: b){
            System.out.println(b4);
        }


        // String to int
        String s6 = "10";
        int i = Integer.parseInt(s6);
        System.out.println(i);

        // String to double
        String s7 = "10.5";
        double d = Double.parseDouble(s7);
        System.out.println(d);

        // String to long
        String s8 = "100000000000000000";
        long l = Long.parseLong(s8);
        System.out.println(l);

        // String to float
        String s9 = "10.5";
        float f = Float.parseFloat(s9);
        System.out.println(f);


        // String to boolean
        String s10 = "true";
        boolean g = Boolean.parseBoolean(s10);
        System.out.println(g);


        // String to String
        String s11 = "Hrishi";
        String h = String.valueOf(s11);
        System.out.println(h);

        // char array to String
        char[] ch1 = {'H','r','i','s','h','i'};
        String s12 = String.valueOf(ch1);
        System.out.println(s12);


        //question

        String ta = "A";
        ta= ta.concat("B");
        String tb = "C";
        ta = ta.concat(tb);
        ta.replace('C','D');
        ta = ta.concat(tb);
        System.out.println(ta);  //ABCC



        String str = " ";
        str.trim();
        System.out.println(str.equals("") + " " + str.isEmpty()); // false false



        String sr = "Hrishi Darade";
        int len = sr.trim().length();    //trim will remove the leading and trailing spaces does not remove the spaces in between
        System.out.println(len);


        String aa = "hello world";
        aa.trim();
        int aab = aa.indexOf(" ");
        System.out.println(aab); // 5



     String ff = new String("hello");
     String ffq = "hello";
     String ddde = new String("hello");

     System.out.println(ff.equals(ffq));
     System.out.println(ff.equals(ddde));




    }
}
