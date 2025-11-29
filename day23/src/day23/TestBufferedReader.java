package day23;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TestBufferedReader {
    public static void main(String[] args) throws IOException {
        FileReader fr = new FileReader("D:/aaa/buffer.txt");
        BufferedReader br = new BufferedReader(fr);
        String str;
       while((str=br.readLine())!=null){
           System.out.println(str);
       }
       br.close();
    }
}
