package day23;

import java.io.File;

public class Test {
    public static void main(String[] args) {
        //第一种构造方法
        //磁盘上的文件夹
        //File file =new File("/D:/aaa");
        //磁盘上的文件
        //File file =new File("/D:/hello.txt");

        //第二种构造方法
//        File file1=new File("/D:/aaa","hello.txt");
//        File file2=new File("/D:/aaa","bbb");

        //第三种构造方法
//        File dir=new File("/D:/aaa");
//        File file3=new File(dir,"bbb");

        //常用方法
       // File file =new File("/D:/aaa/xxx.txt");
        //创建一个新的空文件
        //如果创建的文件不存在，就创建一个新的空文件，返回true
        //如果创建的文件存在，则返回false，不会创建新的文件
//        try {
//            System.out.println(file.createNewFile());
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }


        //创建目录的方法
        //如果目录不存在，则是创建目录并返回一个true，如果目录存在，则不创建，返回false
        //mkdir的方法，只能创建当前一级目录，如果当前上级目录不存在，则创建失败，返回false
        File file =new File("D:/aaa/ccc/eee");
//        boolean mkdir= file.mkdir();
        //System.out.println(mkdir);

        //mkdirs方法，如果父目录不存在，会一并创建出来
        System.out.println(file.mkdirs());

    }
}
