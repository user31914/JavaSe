package HomeWork2;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws IOException {
        //1）客户端从键盘接收要上传的文件名，如果文件不存在，
        // 则提示用户文件不存在，直到用户输入的文件存在
        //2）客户端将要上传的文件名发送给服务器端，告知服务器，要上传文件
        Socket socket = new Socket("localhost", 1234);
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入需要上传文件的文件名:");
        File file;
        String name;
        while (true) {
           name = sc.nextLine();
            file = new File(name);
            if (!file.exists()) {
                System.out.println("文件不存在请重新输入:");
            }
            else{
                break;
            }
        }
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        out.println("客户端将要上传文件给服务器端");
        out.println(name);
        if(in.readLine().equalsIgnoreCase("NO")){
            System.out.println("【服务器端】拒绝接收上传文件");
            out.close();
            in.close();
        }
        else{
            System.out.println("【服务器端】同意上传文件");
        }
      FileInputStream fis = new FileInputStream(file);
        BufferedInputStream bis = new BufferedInputStream(fis);
        BufferedOutputStream bos = new BufferedOutputStream(socket.getOutputStream());
        byte[] b = new byte[1024];
        int len;
        while ((len = bis.read(b)) != -1) {
            bos.write(b,0,len);
        }
        System.out.println("【客户端】上传文件成功");
        bis.close();
        bos.close();
        socket.close();


    }


}
