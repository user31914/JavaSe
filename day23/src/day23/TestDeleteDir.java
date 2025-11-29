package day23;

import java.io.File;

public class TestDeleteDir {
    public static void main(String[] args) {


//        File[] files = dir.listFiles();
//        for (int i = 0; i < files.length; i++) {
//            files[i].delete();
//        }
//        boolean delete = dir.delete();
//        System.out.println(delete);
        File dir=new File("D:/aaa/ccc");
        deleteDir(dir);
    }
    public static void deleteDir(File dir) {
        if(dir.isDirectory()){
            File[] files = dir.listFiles();
            for(File file : files){
                if(file.isFile()){
                    file.delete();
                }
                else{
                    deleteDir(file);
                }
            }
        }
        dir.delete();
    }
}
