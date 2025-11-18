package String;

public class HeapAndSCP {
    public static void main(String[] args){
        String a1 = new String("Spring"); /* 1 obj is created in the String Constant Pool(SCP) which is "Spring" literal
                                                     1 obj is created in the Heap which is "Spring" has a1 as reference variable
                                                     in total 2 obj
                                                            */

        a1.concat("Fall");/*  "Fall" is the constant literal so its 1 obj is created in the SCP
                                   .concat is the runtime operation so its obj is created in heap as "SpringFall" which dont have any
                                   ref variable so it is eligible for garbage collection
                                   in total two obj
                               */

        String a2 = a1.concat("Winter");  /*  "Winter" is the constant literal so its one obj is created in SCP
                                                    Although any obj is not have the explicit reference variable in SCP
                                                    the JVM maintain the implicit ref variable for obj in SCP
                                                    After that .concat is the run time operation so its obj is created in the heap as
                                                    "SpringWinter" with reference variable a2
                                                    In total 2 obj
                                                */
        a2.concat("Summer");/*  "Summer" is the constant literal so its 1 obj is created in the SCP
                                   .concat is the runtime operation so its obj is created in heap as "SpringWinterSummer" which dont have any
                                   ref variable so it is eligible for garbage collection
                                   in total two obj
                               */


        System.out.println("a1: "+a1);  //Spring
        System.out.println("a2: "+a2);  //SpringWinter


        String s1 = new String("you can't change me");
        String s2 = new String("you can't change me");
        System.out.println("s1==s2: " + (s1 == s2)); // false the reason of this is the both s1 and s2 are referring to the different objects in the heap

        String s3 = "you can't change me";
        System.out.println("s1==s3: " + (s1 == s3)); // false the reason of this is the both s1 and s3 are referring to the different objects one is in the heap and other is in the SCP

        String s4 = "you can't change me";
        System.out.println("s3==s4: " + (s3 == s4)); // true the reason of this is the both s3 and s4 are referring to the same object in the SCP

        String s5 = "you can't " + "change me";   // here the both the literals are constant so the compiler will concatenate the both literals at the compile time and create the single object in the SCP
        System.out.println("s4==s5: " + (s4 == s5)); // true the reason of this is the both s4 and s5 are referring to the same object in the SCP

        String s6 = "you can't ";    // here the s6 is the literal constant so the compiler will create the object in the SCP
        String s7 = s6 + "change me"; // here s6 is not the literal constant so the compiler will not concatenate the s6 and "change me" at the compile time so the s7 will be created in the heap
                                        // and the s7 will have the reference variable for "you can't change me" in the heap
        System.out.println("s4==s7: " + (s4 == s7)); // false the reason of this is the both s4 and s7 are referring to the different objects one is in the SCP and other is in the heap


        final String s8 = "you can't ";
        String s9 = s8 + "change me"; // here s8 is the literal constant because of the final keyword so the compiler will concatenate the s8 and "change me" at the compile time so the s9 will be created in the SCP
        System.out.println("s4==s9: " + (s4 == s9)); // true the reason of this is the both s4 and s9 are referring to the same object in the SCP

    }
}
