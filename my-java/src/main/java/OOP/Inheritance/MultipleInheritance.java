package OOP.Inheritance;

interface Magic {
    void show();
}

interface Science {
    void show();
}

public interface MultipleInheritance extends Magic, Science {
    void show();
}

class Test implements MultipleInheritance {
    public void show() {
        System.out.println("Multiple Inheritance");
    }

    public static void main(String[] args) {
        Test t = new Test();
        t.show();
    }
}
