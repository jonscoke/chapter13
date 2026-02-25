package com.edu.arrays_;

import java.util.Arrays;
import java.util.Comparator;

/**
 * @author 黄家鹏
 * @version 1.0
 */
public class ArrayExercise02 {
    public static void main(String[] args) {

        Book02[] book = new Book02[4];
        book[0] = new Book02("红楼梦", 100);
        book[1] = new Book02("金瓶梅新", 90);
        book[2] = new Book02("青年文摘20年", 5);
        book[3] = new Book02("java从入门到放弃~", 300);



        Arrays.sort(book, new Comparator() {
            //这里是对Book数组排序，因此  o1 和 o2 就是Book对象
            @Override
            public int compare(Object o1, Object o2) {
                Book02 book1 = (Book02) o1;
                Book02 book2 = (Book02) o2;
                double priceVal = book2.getPrice() - book1.getPrice();
                //这里老师进行了一个转换
                //如果发现返回结果和我们输出的不一致，就修改一下返回的 1 和 -1
                if(priceVal > 0) {
                    return  -1;
                } else  if(priceVal < 0) {
                    return 1;
                } else {
                    return 0;
                }
            }
        });
        System.out.println(Arrays.toString(book));

//        Arrays.sort(book, new Comparator() {
//            @Override
//            public int compare(Object o1, Object o2) {
//
//                Book02 book1=(Book02) o1;
//                Book02 book2=(Book02) o2;
//                return book2.getName().length()-book1.getName().length();
//            }
//        });
//        System.out.println(Arrays.toString(book));
//
    }
}

class Book02 {
    private String name;
    private double price;

    public Book02(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Book02{" +
                "name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
