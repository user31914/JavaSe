package day23;

import java.io.FileReader;
import java.io.IOException;

public class TestReader {
    public static void main(String[] args) throws IOException {
        FileReader fr = new FileReader("D:/aaa/buffer.txt");
       // int read = fr.read();
        //System.out.println((char)read);//读取一个字符
        //文件读取  如果读到null直接返回 -1
//        while (read != -1){
//            System.out.print((char)read);
//            read=fr.read();
//        }

//        char[]ch=new char[1024];
//        int len = fr.read(ch);//将字符存入数组中，并返回一共存入多少个字符
//        System.out.println(len);
//        System.out.println(new String(ch,0,len));

        char[] buf = new char[1024];
        fr.skip(3);//跳跃3个字符再读取
        int len = fr.read(buf, 0, 7);//指定读取7个字符
        System.out.println(len);
        System.out.println(new String(buf, 0, len));
    }
}
