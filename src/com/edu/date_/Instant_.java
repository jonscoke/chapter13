package com.edu.date_;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;

/**
 * @author 韩顺平
 * @version 1.0
 */
public class Instant_ {
    public static void main(String[] args) {

        //1.通过 静态方法 now() 获取表示当前时间戳的对象
        Instant now = Instant.now();
        System.out.println(now);
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
                .withZone(ZoneId.systemDefault());
        String format = dateTimeFormatter.format(now);
        System.out.println(format);
        //2. 通过 from 可以把 Instant转成 Date
        Date date = Date.from(now);
        System.out.println(date);
        SimpleDateFormat oldFormatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String formatted = oldFormatter.format(date); // 成功
        System.out.println(formatted);

        //3. 通过 date的toInstant() 可以把 date 转成Instant对象
        Instant instant = date.toInstant();
        System.out.println(instant);
        String format1 = dateTimeFormatter.format(instant);
        System.out.println(format1);
    }
}
