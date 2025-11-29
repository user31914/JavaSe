package day24;

import java.io.*;

public class TestSysstem {
    public static void main(String[] args) throws IOException {

        //从键盘上接收参数
        //方式一：
//        Scanner sc = new Scanner(System.in);
//        String next = sc.next();

        //方式二：
//        InputStream in=System.in;
//        InputStreamReader isr=new InputStreamReader(in);
//        BufferedReader br=new BufferedReader(isr);
//        System.out.println("请输入姓名:");
//        String string = br.readLine();
//        System.out.println("姓名是:"+string);

        //打印流
//        PrintStream ps=System.out;
//        ps.println("Hello World");

        //错误流
        //System.err.println("错误输出");

        //printf
//        double d=123.456;
//        System.out.printf("%6.2f", d);//表示有六位字符，小数点后面保留两位，会四舍五入

//        int age=20;
//        String name="李白";
//        System.out.printf("你好,%s,你的年龄是%d",name,age);

        //将标准输入和输出进行扭转

        FileInputStream fis=new FileInputStream("D:/aaa/hello.txt");
        System.setIn(fis);//重新分配"标准"输入流
        FileOutputStream fos=new FileOutputStream("D:/aaa/hello2.txt");
        System.setOut(new PrintStream(fos));//重新分配"标准"输入流

        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String line;
        while((line=br.readLine())!=null){
            System.out.println(line);
        }
        br.close();
    }
}