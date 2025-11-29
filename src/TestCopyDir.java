import java.io.*;

public class TestCopyDir {
    public static void main(String[] args) throws IOException {
     copyDir(new File("D:/aaa"),new File("D:/bbb"));
    }
    public static void copyDir(File src, File dest) throws IOException {
        if (!dest.exists()) {
            dest.mkdirs();
        }
        File[] files = src.listFiles();
        for (File file : files) {
            if (file.isFile()) {
             copyFile(file,new File(dest,file.getName()));
            }
            else{
                copyDir(file,new File(dest,file.getName()));
            }
        }

    }
    public static void copyFile(File srcFile, File destFile) throws IOException {

        BufferedInputStream bis = new BufferedInputStream(new FileInputStream(srcFile));
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(destFile));
        byte[] buf = new byte[1024];
        int len;
        while((len=bis.read(buf))!=-1){
            bos.write(buf, 0, len);
        }
        bos.close();
        bis.close();
    }
}
