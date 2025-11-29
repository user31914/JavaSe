import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.Socket;

public class UploadClient {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost",8888);
        System.out.println("连接成功，正在上传文件...");
        BufferedInputStream bis=new BufferedInputStream(new FileInputStream("D:/教育部学籍在线验证报告_黄华.zip"));
        BufferedOutputStream bos=new BufferedOutputStream(socket.getOutputStream());
        byte[] buf=new byte[1024];
        int len;
        while((len=bis.read(buf))!=-1){
            bos.write(buf,0,len);
        }
        bos.close();
        bis.close();
        System.out.println("【客户端】上传完毕");
        socket.close();
    }
}
