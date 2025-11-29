package day16.Homework.Homework2;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class GamePlanning {
    public static void main(String[] args) {
        //2、王者荣耀策划上线新英雄皮肤，需要1788点券，从9月2日起开始上线，第一周购买，8折优惠，第2周购买，
        // 9折优惠,第2周以后，全价，4周后，皮肤下线。现在有以下玩家，李白9月5日购买，李信 9月10日购买，
        // 白起 9月28日购买，李元芳10月10日购买，分别显示玩家购买新皮肤的情况(购买时间，是否购买成功，所花点券)
         Player p1=new Player("李白", LocalDate.of(2025, 9, 5));
        Player p2=new Player("李信", LocalDate.of(2025, 9, 10));
        Player p3=new Player("白起", LocalDate.of(2025, 9, 28));
        Player p4=new Player("李元芳", LocalDate.of(2025, 10, 10));
        Player[]players={p1,p2,p3,p4};
        for(Player p:players){
             if(getDiscount(p.getBuyDate())==8){
                System.out.println(p.getName()+"购买皮肤日期为"+p.getBuyDate()+",成功购买，" +
                        "花费"+8*0.1*1788+"点券");
            }
            else if(getDiscount(p.getBuyDate())==9){
                System.out.println(p.getName()+"购买皮肤日期为"+p.getBuyDate()+",成功购买，" +
                        "花费"+9*0.1*1788+"点券");
            }
            else if(getDiscount(p.getBuyDate())==10){
                System.out.println(p.getName()+"购买皮肤日期为"+p.getBuyDate()+",成功购买，" +
                        "花费"+10*0.1*1788+"点券");
            }
            else{
                System.out.println(p.getName()+"购买皮肤日期为"+p.getBuyDate()+",无法购买，皮肤已下线");
            }
        }
    }

    public static int getDiscount(LocalDate buyDate){
        LocalDate startDate = LocalDate.of(2025, 9, 2);
        long days= ChronoUnit.DAYS.between(startDate, buyDate);
        if(days<=7){
            return 8;
        }
        else if(days<=14){
            return 9;
        }
        else if(days<=28){
            return 10;
        }
        else{
            return 0;
        }
    }
}
