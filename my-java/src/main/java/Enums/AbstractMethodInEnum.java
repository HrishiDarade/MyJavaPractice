package Enums;

public enum AbstractMethodInEnum {

    ADD {
        @Override
        public int apply(int a, int b) {
            return a + b;
        }
    },
    SUBTRACT {
        @Override
        public int apply(int a, int b) {
            return a - b;
        }
    },
    MULTIPY {
        @Override
        public int apply(int a, int b) {
            return a * b;
        }
    },

    DIVIDE {
        @Override
        public int apply(int a, int b) {
            return a / b;
        }
    };


    public abstract int apply(int a, int b) ;
}


