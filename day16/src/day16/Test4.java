package day16;

import java.time.Instant;

public class Test4 {
    public static void main(String[] args) {
        Instant instant = Instant.now();
        //获取时间戳
        long l=instant.toEpochMilli();
        System.out.println(l);

//        Instant it=Instant.now();
//        System.out.println(it);
        //具有时间偏量
        //东八区
//        OffsetDateTime datetime=it.atOffset(ZoneOffset.ofHours(8));
//        System.out.println(datetime);
        //将offsetDateTime转成LocalDateTime
//        System.out.println(datetime.toLocalDateTime());
//将时间戳转成instant类
//        System.out.println(Instant.ofEpochMilli(System.currentTimeMillis()));
    }
}
