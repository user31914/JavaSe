package day23;

import java.io.File;
import java.io.IOException;

public class TestFileOther {
    public static void main(String[] args) throws IOException {
        File file=new File("D:/aaa/bbb/hi.txt");
//        System.out.println(file.getName());//文件名字
//        System.out.println(file.length());//文件大小
//        System.out.println(file.getParent());//父目录
//        System.out.println(file.setWritable(false));//设置文件不可写
//        System.out.println(file.canExecute());//是否可执行
//        System.out.println(file.canRead());//是否可读
//        System.out.println(file.canWrite());//是否可写

//        System.out.println(file.getPath());//文件路径
//        System.out.println(file.getAbsolutePath());//绝对路径
//        System.out.println(file.getCanonicalFile());//精准路径

        //获得文件最后修改时间(时间戳)，再转换成localDateTime模式
//        long l=file.lastModified();
//        Instant instant = Instant.ofEpochMilli(l);
//        LocalDateTime localDateTime = LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
//        System.out.println(localDateTime);

        //获取磁盘分区总容量
//        System.out.println(file.getTotalSpace());
//        System.out.println(file.getFreeSpace());//分区可用容量
//        System.out.println(file.getUsableSpace());//JVM可用分区容量
//
//        for (File listRoot : file.listRoots()) {
//            System.out.println(listRoot);
//            System.out.println("总的空间容量:"+listRoot.getTotalSpace());
//            System.out.println("可用的空间容量:"+listRoot.getFreeSpace());
//        }
        //将文件进行重命名，可以将文件命名到其他目录或盘符下
        //可以实现剪切工作
        //System.out.println(file.renameTo(new File("D:/aaa/bbb/hi.txt")));

        System.out.println(file.isHidden());

    }
}
