package com.example;

import Enums.AbstractMethodInEnum;
import org.junit.Test;

public class EnumTest {

    @Test
    public void divide(){
        System.out.println(AbstractMethodInEnum.DIVIDE.apply(10, 2));
    }

    @Test
    public void add(){
        System.out.println(AbstractMethodInEnum.ADD.apply(10, 2));
    }

    @Test
    public void subtract(){
        System.out.println(AbstractMethodInEnum.SUBTRACT.apply(10, 2));
    }

    @Test
    public void multiply(){
        System.out.println(AbstractMethodInEnum.MULTIPY.apply(10, 2));
    }

}
