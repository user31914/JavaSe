package day22;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Test2 {
    public static void main(String[] args) {
        String str1="a,b,c,d";
        String str2="e,f,g,h";
        List<String>list= Arrays.asList(str1,str2);
//        list.stream().map(Test2::getStream).forEach(
//                s->{s.forEach(System.out::println);});

        Stream<String> stringStream = list.stream().flatMap(Test2::getStream);
        stringStream.forEach(System.out::println);

    }
    public static Stream<String> getStream(String str){
        String[]strs=str.split(",");
        return Arrays.stream(strs);
    }
}
