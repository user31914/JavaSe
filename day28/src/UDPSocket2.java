import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class UDPSocket2 {
    public static void main(String[] args) throws IOException {
        //创建一个Socket
        DatagramSocket socket = new DatagramSocket(3333);
        byte[] buf = new byte[1024];
        DatagramPacket packet = new DatagramPacket(buf, buf.length);
        //接收消息
        socket.receive(packet);
        String received = new String(buf, 0, packet.getLength(), "UTF-8");
        System.out.println(received);
    }
}
