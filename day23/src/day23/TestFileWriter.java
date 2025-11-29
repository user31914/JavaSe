package day23;

import java.io.IOException;

public class TestFileWriter {
    public static void main(String[] args) throws IOException {
        //创建文件字符输出流

        //用try  catch语句块包裹创建的字符输出流，可以监控是否完成写入数据，
        // 及时将数据写入文件中，而不是缓存在流中
//        try(FileWriter fw = new FileWriter("D:/aaa/hello.txt",true)){
//            fw.write("Hello World");
//        }
//        catch(IOException e){
//            e.printStackTrace();
//        }
        //将数据写入文件需要刷新或者关闭流才能将流中缓存的数据写出文件中
        //fw.flush();//刷新流
        //fw.close();//关闭流

//        File file =new File("D:/aaa/ccc.txt");
//        //FileWriter fw = new FileWriter(file);
//
//        //FileWriter fw = new FileWriter(file,true);
//         FileWriter fw = new FileWriter("D:/aaa/hh.txt");
//
//        fw.write("Hello World");
//        fw.write("\n");
//        fw.write("JAVASE");
//        fw.close();


    }
}
