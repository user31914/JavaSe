package day23;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class TestBufferedWriter {
    public static void main(String[] args) throws IOException {
        FileWriter fw = new FileWriter("D:/aaa/buffer.txt");
        BufferedWriter bw = new BufferedWriter(fw);
        bw.write("Hello");
        bw.newLine();
        bw.write("JAVASE!!!");
        bw.close();
    }
}
