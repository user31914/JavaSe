package day23;

import java.io.File;
import java.io.IOException;

public class TestDelete {
    public static void main(String[] args) throws IOException {
        File  file=new File("D:/aaa/xxx.txt");
        //file.createNewFile();
        //文件删除
        //如果删除成功则是返回true，如果返回失败则是返回false
//        boolean delete = file.delete();
//        System.out.println(delete);
//       当虚拟机关闭的时候删除文件
        //file.deleteOnExit();
        //创建一个临时文件
        File tempFile=File.createTempFile("haunghua",".txt");
        //找到临时文件的路径
        System.out.println(tempFile.getAbsolutePath());
    }
}
