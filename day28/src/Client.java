import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost",1234);
        System.out.println("连接服务器");
        OutputStream outputStream = socket.getOutputStream();
        PrintWriter printWriter = new PrintWriter(outputStream);

        InputStream inputStream = socket.getInputStream();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入聊天内容：");
        while(true){
            String str = scanner.nextLine();
            printWriter.println(str);
            printWriter.flush();
            if(str.equals("bye")){
                break;
            }
            str=bufferedReader.readLine();
            System.out.println("【服务端】:"+str);
            if(str.equals("bye")){
                break;
            }
        }
        bufferedReader.close();
        printWriter.close();
        socket.close();
    }
}
