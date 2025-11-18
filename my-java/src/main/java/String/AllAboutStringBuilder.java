package String;

public class AllAboutStringBuilder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();

        sb.append("durga")
                .append("solutions")
                .reverse()
                .insert(2, "xyz")
                .delete(3,7)
                .delete(0, sb.length());
        System.out.println(sb);
        System.out.println(sb.length());


        StringBuilder sb1 = new StringBuilder(5);
        String s = "";

        if(sb1.equals(s)){                                   //here the .equals method is used og the Object class which checks the reference
            System.out.println("match1");
        }
        else if (sb1.toString().equals(s.toString())) {        //here the .equals method of String class which checks the content
            System.out.println("match2");
        }
        else {
            System.out.println("nomatch");
        }


        System.out.println("Hello "+ new StringBuilder(" Java SE 8"));   //it already have the toString() method is overriden
        System.out.println("hello "+new MyString(" Java msg"));


    }
}
class MyString{
    String msg;
    MyString(String msg){
        this.msg =msg;
    }
    public String toString(){
        return msg;
    }
}
