package com.edu.wrapper;

/**
 * @author 黄家鹏
 * @version 1.0
 */
public class wrapper01 {
    public static void main(String[] args) {
        int n1 =10;
        //jdk5以前
        //装箱
        Integer integer = new Integer(n1);
        Integer integer1 = Integer.valueOf(n1);
        //拆箱
        int i = integer1.intValue();
        System.out.println("new Integer(n1) "+integer);
        System.out.println("Integer.valueOf(n1) "+integer1);
        System.out.println("intValue() "+i);

        //自动拆装箱
        Integer integer2 = 20;
         int n2 = integer2;

    }
}
