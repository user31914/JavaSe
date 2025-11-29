import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class UploadServer {
    public static void main(String[] args) throws IOException {
        ServerSocket server=new ServerSocket(8888);
        System.out.println("等待连接....");
        Socket accept = server.accept();
        System.out.println("连接成功，等待上传文件");
        InputStream inputStream = accept.getInputStream();
        BufferedInputStream bis = new BufferedInputStream(inputStream);
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream("D:/报告.zip"));
        byte[] buffer = new byte[1024];
        int len = 0;
        while ((len = bis.read(buffer)) != -1) {
            bos.write(buffer, 0, len);
        }
        bos.close();
        bis.close();
        System.out.println("【服务端上传完毕】");
        accept.close();
        server.close();
    }
}
