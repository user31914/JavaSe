package day19;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class TestMap {
    public static void main(String[] args) {
        Map<String,Integer> map = new HashMap<>();
        map.put("数学", 100);
        map.put("语文",80);
        map.put("英语",70);
//        Set<String> keys = map.keySet();
//        for (String key : keys) {
//            System.out.println(key+" "+map.get(key));
//        }

        //效率更高
        Set<Map.Entry<String, Integer>> entries = map.entrySet();
        for (Map.Entry<String, Integer> entry : entries) {
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }

    }
}
