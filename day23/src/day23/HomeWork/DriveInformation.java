package day23.HomeWork;

import java.io.File;
import java.io.IOException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class DriveInformation {
    public static void main(String[] args) throws IOException {
        File[] files = File.listRoots();
        for (File file : files) {
            System.out.println(file);
            File[] files1 = file.listFiles();
            for (File file1 : files1) {
                if(file1.isFile()){
                   String ld= getTime(file1);
                    System.out.println(ld+"\t"+file1.length()+"\t"+file1.getName());
                }
                else{
                    String time = getTime(file1);
                    System.out.println(time+"\t"+"<DIR>"+"\t"+file1.getName());
                }
            }
        }

    }
    public static String getTime(File file){
        long l=file.lastModified();
        Instant in=Instant.ofEpochMilli(l);
        LocalDateTime ld=LocalDateTime.ofInstant(in, ZoneId.systemDefault());
        DateTimeFormatter dtf=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return dtf.format(ld);
    }
}
