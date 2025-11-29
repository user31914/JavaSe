package HomeWork1;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

public class Server {
    public static void main(String[] args) throws IOException {
        //1.通过TCP协议完成网络版猜数游戏。服务器端随机生成一个1到100之间的数字，
        // 客户端进行猜数，服务器端会根据客户端猜的结果给出高低提示，直到猜中为止
        Random r = new Random();
        int number = r.nextInt(100)+1;
        ServerSocket server = new ServerSocket(8888);
        System.out.println("服务器端启动，准备接收服务端的数字...");
        Socket socket = server.accept();
        System.out.println("服务器端随机生成的数字是:"+number);
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        while (true) {
            String string = br.readLine();
            int i = Integer.valueOf(string);
            System.out.println("【客户端】输入的数字是:"+i);
            if (i == number) {
             bw.write("猜对了"+ System.lineSeparator());
             bw.close();
             br.close();
             break;
            }
            else if(i<number){
                bw.write("猜小了"+ System.lineSeparator());
                bw.flush();
            }
            else if(i>number){
                bw.write("猜大了"+ System.lineSeparator());
                bw.flush();
            }

        }
        socket.close();
        server.close();
    }
}
