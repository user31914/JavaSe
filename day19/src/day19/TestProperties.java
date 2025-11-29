package day19;

import java.io.*;
import java.util.Properties;

public class TestProperties {
    public static void main(String[] args) throws IOException {
        Properties prop = new Properties();
        prop.load(new InputStreamReader(new FileInputStream("D:\\project\\" +
                "tea-project\\tenStudy\\src\\day19\\user.properties")));
        System.out.println(prop.getProperty("username"));
        System.out.println(prop.getProperty("password"));
    }
}
