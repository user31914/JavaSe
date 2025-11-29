package day04;

public class Demo {
    public static void main(String[] args) {
        int a = 130;

        System.out.println(Integer.toBinaryString(a));
        System.out.println(Integer.toBinaryString(Byte.MAX_VALUE));
        System.out.println(Integer.toBinaryString(Byte.MIN_VALUE));
        //10000000
        //2
        System.out.println(Integer.toBinaryString(2));
        System.out.println(Integer.toBinaryString(-2));
        // 将 byte 转换为二进制字符串
        System.out.println(String.format("%8s", Integer.toBinaryString(Byte.MAX_VALUE & 0xFF)).replace(' ', '0'));
        System.out.println(String.format("%8s", Integer.toBinaryString((Byte.MAX_VALUE+1) & 0xFF)).replace(' ', '0'));
        String binaryString = String.format("%8s", Integer.toBinaryString(Byte.MIN_VALUE & 0xFF)).replace(' ', '0');
        System.out.println(binaryString);
        //11111111
        //10000000
        //10000001
    }
}
