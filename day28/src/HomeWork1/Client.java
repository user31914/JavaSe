package HomeWork1;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws IOException {
        System.out.println("欢迎来到猜数字游戏");
        Socket socket = new Socket("localhost",8888);
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入你要猜的数字，数字范围是1-100");
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        while (true) {
         String num=sc.next();
         bw.write(num+ System.lineSeparator());
         bw.flush();
            String string = br.readLine();
            System.out.println("【服务器端】:"+string);
            if (string.equals("猜对了")) {
                bw.close();
                br.close();
                break;
            }
        }
        socket.close();
    }
}
