import java.io.*;

public class Test {
    public static void main(String[] args) throws IOException {
        FileInputStream  fileInputStream=new FileInputStream("D:/aaa.hello_11.txt");
        BufferedInputStream bis=new BufferedInputStream(fileInputStream);
        FileOutputStream fos=new FileOutputStream("D:/aaa/hello.txt");
        BufferedOutputStream bos=new BufferedOutputStream(fos);
        byte[]bytes=new byte[1024];
        int x;
        while((x=bis.read(bytes))!=-1){
            fos.write(bytes,0,x);
        }
        bis.close();
        fos.close();
    }
}
