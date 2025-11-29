import java.io.*;
import java.net.URL;
import java.net.URLConnection;

public class URLTest {
    public static void main(String[] args) throws IOException {
        URL url = new URL("https://inews.gtimg.com/om_bt/OwEBm_ec2RV6umOv_wan5oMxvTXWq4cMxch7Cva8wPjKIAA/0");
//        System.out.println(url.getPort());
//        System.out.println(url.getHost());
//        System.out.println(url.getFile());
//        System.out.println(url.getProtocol());

        URLConnection uc=url.openConnection();
        InputStream inputStream = uc.getInputStream();
        BufferedInputStream bis = new BufferedInputStream(inputStream);
        BufferedOutputStream bos=new BufferedOutputStream(new FileOutputStream("D:/aaa/baidu.jpg"));
        byte[] buffer=new byte[1024];
        int len;
        while((len=bis.read(buffer))!=-1){
            bos.write(buffer,0,len);
        }
        bos.close();
        bis.close();



    }
}
