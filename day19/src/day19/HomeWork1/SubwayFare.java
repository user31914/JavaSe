package day19.HomeWork1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

public class SubwayFare {
    public static void main(String[] args) {
        List<Passenger>list = new ArrayList<Passenger>();
        list.add(new Passenger("李白","凤凰山站","万寿路站"));
        list.add(new Passenger("杜甫","河滨公园站","南京工业大学站"));
        HashMap<String,Integer> map=new LinkedHashMap<>();
        map.put("沿山大道站",1);
        map.put("凤凰山站",2);
        map.put("文德路站",3);
        map.put("河滨公园站",4);
        map.put("康安路站",5);
        map.put("南京工业大学站",6);
        map.put("兴隆路站",7);
        map.put("万寿路站",8);
        map.put("国际健康中心站",9);
        for(Passenger p:list){
            int count=getStationCount(map,p);
            if(count>0){
                System.out.println(p.getName()+"从"+p.getStart()+"上地铁,"+p.getEnd()+"下地铁,一共乘坐"+count+"站,花费"+getFee(count)+"元");
            }
            else{
                System.out.println(p.getName()+"输入的站点存在错误");
            }
        }
    }
    public static int getStationCount(HashMap<String,Integer> map,Passenger passenger){
        if(!map.containsKey(passenger.getStart())||!map.containsKey(passenger.getEnd())){
            return -1;
        }
        int stationCount=Math.abs(map.get(passenger.getEnd())-map.get(passenger.getStart()));
        return stationCount;
    }
    public static int getFee(int stationCount){
        if(stationCount<=3){
            return 2;
        }
        else if(stationCount<=5){
            return 3;
        }
        else if(stationCount<=7){
            return 4;
        }
        else{
            return 5;
        }
    }

}
