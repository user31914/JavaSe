package day24;

import java.io.*;

public class TestData {
    public static void main(String[] args) throws IOException {
        DataOutputStream dos = new DataOutputStream(new FileOutputStream("D:/aaa/x.xx"));
        Emp emp = new Emp();
        emp.setAge(20);
        emp.setName("XXX");
        dos.writeUTF(emp.getName());
        dos.writeInt(emp.getAge());
        dos.close();

        DataInputStream dis = new DataInputStream(new FileInputStream("D:/aaa/x.xx"));
        System.out.println(dis.readUTF());
        System.out.println(dis.readInt());
        dis.close();
    }
}
