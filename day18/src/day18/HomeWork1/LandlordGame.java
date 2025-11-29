package day18.HomeWork1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class LandlordGame {
    public static void main(String[] args) {
        //1.现有一副扑克牌，54张，排列顺序为大王、小王、黑桃A K Q J 10 9 8 7 6 5 4 3 2、
        // 红桃A K Q J 10 9 8 7 6 5 4 3 2、梅花A K Q J 10 9 8 7 6 5 4 3 2、方块A K Q J 10 9 8 7 6 5 4 3 2，
        // 现有三个玩家李白、杜甫、白居易要玩斗地主游戏。实现玩家分牌处理，及手中牌的排序和展示
        //要求：
        //1）在开始分牌前，先将整副牌洗乱，然后三个玩家依次分牌，每个人分到17张牌，底牌剩3张。
        //2）将每个玩家手里的牌，按花色排列并展示
        //3）展示3张底牌
        List<String> cards = new ArrayList<>();
        List<String> libai = new ArrayList<>();
        List<String> dufu = new ArrayList<>();
        List<String> baijuyi = new ArrayList<>();
        List<String> landlord = new ArrayList<>();
        cards.add("大王");
        cards.add("小王");
        String[] color = {"黑桃", "红桃", "梅花", "方块"};
        String[] cardValue = {"A", "K", "Q", "J", "10", "9", "8", "7", "6", "5", "4", "3", "2"};
        for (int i = 0; i < color.length; i++) {
            for (int j = 0; j < cardValue.length; j++) {
                String card = color[i] + cardValue[j];
                cards.add(card);
            }
        }
        Collections.shuffle(cards);
        for (int i = 0; i < cards.size(); i++) {
            if (i >= cards.size() - 3) {
                  landlord.add(cards.get(i));
            } else {
                if (i % 3 == 0) {
                    libai.add(cards.get(i));
                } else if (i % 2 == 0) {
                    dufu.add(cards.get(i));
                } else {
                    baijuyi.add(cards.get(i));
                }
            }
        }
        libai=sort(libai);
        dufu=sort(dufu);
        baijuyi=sort(baijuyi);
        landlord=sort(landlord);
        System.out.println("李白的牌:"+libai);
        System.out.println("杜甫的牌:"+dufu);
        System.out.println("白居易的牌:"+baijuyi);
        System.out.println("底牌:"+landlord);
    }
    public static List<String> sort(List<String> card) {
        List<String> sortedCards = new ArrayList<>();
        if(card.contains("大王")){
            sortedCards.add("大王");
        }
        if(card.contains("大王")){
            sortedCards.add("小王");
        }
      List<String> temp1 = new ArrayList<>();
        List<String> temp2 = new ArrayList<>();
        List<String> temp3 = new ArrayList<>();
        List<String> temp4 = new ArrayList<>();
        for(int i = 0; i < card.size(); i++){
            if(card.get(i).contains("黑桃")&&!card.get(i).equals("小王")&&!card.get(i).equals("大王")){
                temp1.add(card.get(i));
            }
             if(card.get(i).contains("红桃")&&!card.get(i).equals("小王")&&!card.get(i).equals("大王")){
                temp2.add(card.get(i));
            }
             if(card.get(i).contains("梅花")&&!card.get(i).equals("小王")&&!card.get(i).equals("大王")){
                temp3.add(card.get(i));
            }
            if(card.get(i).contains("方块")&&!card.get(i).equals("小王")&&!card.get(i).equals("大王")){
                temp4.add(card.get(i));
            }
        }
        temp1=cardSort(temp1);
        //System.out.println("temp1"+temp1);
        temp2=cardSort(temp2);
        //System.out.println("temp2"+temp2);
        temp3=cardSort(temp3);
        //System.out.println("temp3"+temp3);
        temp4=cardSort(temp4);
        //System.out.println("temp4"+temp4);
        for(int i = 0; i < temp1.size(); i++){
            sortedCards.add(temp1.get(i));
        }
        for(int i = 0; i < temp2.size(); i++){
            sortedCards.add(temp2.get(i));
        }
        for(int i = 0; i < temp3.size(); i++){
            sortedCards.add(temp3.get(i));
        }
        for(int i = 0; i < temp4.size(); i++){
            sortedCards.add(temp4.get(i));
        }
        return sortedCards;
    }
    public static List<String> cardSort(List<String> card) {
        //3 4 5 6 7 8 9 10 J Q K A 2 小王  大王
        Collections.sort(card, new Comparator<String>() {
            public int compare(String o1, String o2) {
                if(o1.contains("10")){
                    o1=o1.replace("10", "a");
                }
                if(o1.contains("J")){
                    o1=o1.replace("J", "b");
                }
                 if(o1.contains("Q")){
                    o1=o1.replace("Q", "c");
                }
                if(o1.contains("K")){
                    o1=o1.replace("K", "d");
                }
                 if(o1.contains("A")){
                    o1=o1.replace("A", "e");
                }
                 if(o1.contains("2")){
                   o1=o1.replace("2", "f");
                }
                if(o2.contains("10")){
                    o2=o2.replace("10", "a");
                }
                 if(o2.contains("J")){
                    o2=o2.replace("J", "b");
                }
                 if(o2.contains("Q")){
                    o2=o2.replace("Q", "c");
                }
                 if(o2.contains("K")){
                    o2=o2.replace("K", "d");
                }
                  if(o2.contains("A")){
                    o2=o2.replace("A", "e");
                }
                 if(o2.contains("2")){
                    o2=o2.replace("2", "f");
                }
                return o1.compareTo(o2);
            }
        });
        return card;
    }
}

