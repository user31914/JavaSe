import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;

public class UDPSocket1 {
    public static void main(String[] args) throws IOException {
        DatagramSocket socket = new DatagramSocket(2222);
        String str="有内鬼，停止交易";
        //将字符串转换为bytes字节数组
        byte[] bytes = str.getBytes();
        //创建一个数据包
        DatagramPacket dp=new DatagramPacket(bytes,0,bytes.length,
                new InetSocketAddress("127.0.0.1",3333));
        socket.send(dp);
        socket.close();
    }
}
