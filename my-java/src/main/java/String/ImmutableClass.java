package String;

final class ImmutableClass {
    private int i ;

    ImmutableClass(int i){
        this.i = i;
    }

    public ImmutableClass modify(int i){
        if(this.i == i){
            return this;
        }
        else {
            return new ImmutableClass(i);
        }
    }

    public static void main(String[] args) {

        ImmutableClass im = new ImmutableClass(10);
        ImmutableClass im1 = im.modify(100);
        ImmutableClass im2 = im.modify(10);

        System.out.println(im == im1); // false
        System.out.println(im == im2); // true

    }

}
