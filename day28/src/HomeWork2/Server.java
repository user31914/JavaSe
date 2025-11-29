package HomeWork2;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Server {
    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(1234);
        System.out.println("服务器端启动，等待客户端连接...");
        Socket socket = server.accept();
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter pw = new PrintWriter(socket.getOutputStream(), true);
        Scanner sc = new Scanner(System.in);
        String input = br.readLine();
        System.out.println(input);
        String path = br.readLine();
        String[] split = path.split("/");
        String name = split[split.length - 1];
        System.out.println("【客户端】上传的文件名字为" + name + "是否接收,输入 Yes/No");
        String isReceive = sc.next();
        if (isReceive.equalsIgnoreCase("No")) {
            System.out.println("【服务器端】不接收");
            pw.println("No");
            pw.close();
            br.close();
        }
        System.out.println("【服务器端】同意接收文件");
        System.out.println("请输入接收接收文件的目录:");
        File dir;
        while (true) {
            String src = sc.next();
            dir=new File(src);
            if(!dir.exists()){
                boolean mkdirs = dir.mkdirs();
                if(mkdirs){
                    break;
                }
                else{
                    System.out.println("创建失败,重新输入:");
                }

            }
        }
        pw.println("【服务器端】同意上传文件，请上传");
        BufferedInputStream bis = new BufferedInputStream(socket.getInputStream());
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(dir+"/"+name));
        byte[] buffer = new byte[1024];
        int len;
        while ((len = bis.read(buffer)) != -1) {
            bos.write(buffer, 0, len);
        }
        System.out.println("【服务器端】:上传文件成功");
        bis.close();
        bos.close();
        pw.close();
        br.close();
        socket.close();
        server.close();
    }
}
