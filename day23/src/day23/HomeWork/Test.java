package day23.HomeWork;

import java.io.*;

public class Test {
    public static void main(String[] args) throws IOException {

           copy(new File("D:/aaa/ddd"),new File("D:/aaa/eee"));
    }
    public static void copy(File src, File dst) throws IOException {
        dst.mkdirs();
        File[] files = src.listFiles();
        for(File file : files){
            if(file.isFile()){
                FileReader fr = new FileReader(file);
                File newfile =new File(dst,file.getName());
                FileWriter fw = new FileWriter(newfile);
                BufferedReader br = new BufferedReader(fr);
                BufferedWriter bw = new BufferedWriter(fw);
                String line;
                while((line = br.readLine()) != null){
                    bw.write(line,0,line.length());
                    bw.newLine();
                }
                br.close();
                bw.close();
            }
            else{
                File newFile = new File(dst,file.getName());
                copy(file,newFile);
            }
        }
    }
}
