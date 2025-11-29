package day23.HomeWork;

import java.io.*;

public class CopyDir {
    public static void main(String[] args) throws IOException {
        //2、参考递归删除文件夹的方法，实现使用递归复制文件夹的操作，
        // 要求将文件夹和文件夹下级所有的文件和文件夹全部复制
        copyDir(new File("D:/aaa/ddd"),new File("D:/aaa/eee"));
    }
    public static void copyDir(File srcDir, File destDir) throws IOException {
        destDir.mkdirs();
        File[] files = srcDir.listFiles();
        for (File file : files) {
            if(file.isFile()){
                FileReader fr = new FileReader(file);
                File destFile = new File(destDir, file.getName());
                FileWriter fw = new FileWriter(destFile);
                BufferedReader br = new BufferedReader(fr);
                BufferedWriter bw = new BufferedWriter(fw);
                String str;
                while((str=br.readLine()) != null){
                    bw.write(str,0,str.length());
                    bw.newLine();
                }
                br.close();
                bw.close();
            }
            else{
                File newFile = new File(destDir, file.getName());
                copyDir(file, newFile);
            }
        }

    }
}
