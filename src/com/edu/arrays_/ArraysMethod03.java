package com.edu.arrays_;

import java.util.Arrays;
import java.util.List;

/**
 * @author 黄家鹏
 * @version 1.0
 */
public class ArraysMethod03 {
    public static void main(String[] args) {
        //二分查找
        Integer[] arr = {1, 2, 90, 123, 567};
        int i = Arrays.binarySearch(arr, 123);
        System.out.println(i);

        //拷贝
        Integer[] newarrs = Arrays.copyOf(arr, arr.length-1);
        System.out.println(Arrays.toString(newarrs));

        //填充
        Integer[] integers = {9, 3, 2};
        Arrays.fill(integers, 68);
        System.out.println(Arrays.toString(integers));

        //比较数组是否一致
        boolean equals = Arrays.equals(arr, integers);
        System.out.println(equals);

        //asList方法将数据转化为成一个集合
        List asList = Arrays.asList(2, 8, 5, 7, 6, 4, 3);
        System.out.println(asList);

    }

}
