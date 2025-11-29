package day24;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class TestByteArray {
    public static void main(String[] args) throws IOException {
//        String str="abcdefg";
//        byte[] bytes=str.getBytes();
//        ByteArrayInputStream bais=new ByteArrayInputStream(bytes);
//        int i1 = bais.read();
//        System.out.println((char)i1);
//        int i2 = bais.read();
//        System.out.println((char)i2);
//        bais.mark(1);//标记，下一次reset回到这里，继续读下一个数据(复位操作)
//        int i3 = bais.read();
//        System.out.println((char)i3);
//        bais.reset();
//        int i4 = bais.read();
//        System.out.println((char)i4);

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        while (bos.size()!=10)
            bos.write(System.in.read());
        System.out.println(bos.toString());
    }
}
