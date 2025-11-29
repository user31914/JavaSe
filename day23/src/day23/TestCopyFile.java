package day23;

import java.io.*;

public class TestCopyFile {
    public static void main(String[] args) throws IOException {
      copyFile("D:/aaa/ccc.txt","D:/aaa/ccc_01.txt");
    }
    public static void copyFile(String srcFile, String destFile) throws IOException {
        FileWriter fw = new FileWriter(destFile);
        BufferedWriter bw = new BufferedWriter(fw);

        FileReader fr=new FileReader(srcFile);
        BufferedReader br=new BufferedReader(fr);
        String str;
        while ((str=br.readLine())!=null) {
            bw.write(str);
            bw.newLine();
        }
        bw.close();
        br.close();

    }
}
