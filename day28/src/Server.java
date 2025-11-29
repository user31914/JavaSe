import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Server {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(1234);
        System.out.println("等待客户端连接...");
        Socket accept = serverSocket.accept();
        System.out.println("客户端连接成功");
        InputStream inputStream = accept.getInputStream();
        BufferedReader br = new BufferedReader(new InputStreamReader(inputStream));

        OutputStream outputStream = accept.getOutputStream();
        PrintWriter pw = new PrintWriter(outputStream);
        Scanner sc = new Scanner(System.in);
        while(true){
            String message = br.readLine();
            System.out.println("【客户端】:"+message);
            if(message.equals("bye")){
                break;
            }
            message=sc.nextLine();
            pw.println(message);
            pw.flush();
            if(message.equals("bye")){
                break;
            }
        }
        pw.close();
        br.close();
        accept.close();
        serverSocket.close();

    }
}
