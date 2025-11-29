package day04;

public class ByteCodeExample {
    public static void main(String[] args) {
        //byte num = 127+1+1+1;  // 示例数字，可以修改

        System.out.println(Integer.toBinaryString(-128));
        System.out.println(Integer.toBinaryString(-127));
        System.out.println(Integer.toBinaryString(-126));
        //10000000 11111111 10000000
        //10000001 10000000 11111111
        //10000010 10000001 11111110

        //System.out.println("反码: " + toBinaryStringOnesComplement(num));

//        数字: 127 127+1  -128+1 -127  -126
//        原码: 01111111  +1 10000000 +1  10000001
        // -127 11111111

          //10000000+00000001    10000001
          // 01111111
          // 11111110
         //  10000001
    }

    // 获取原码
    public static String toBinaryStringOriginal(byte num) {
        StringBuilder binary = new StringBuilder();
        if (num < 0) {
            // 负数时，符号位为 1
            binary.append("1");
            num = (byte) (-num);  // 转为正数来表示
        } else {
            binary.append("0");
        }

        // 转换数值部分为二进制，确保是 7 位
        String binaryString = String.format("%7s", Integer.toBinaryString(num & 0x7F)).replace(' ', '0');
        binary.append(binaryString);

        return binary.toString();
    }

    // 获取反码
    public static String toBinaryStringOnesComplement(byte num) {
        StringBuilder binary = new StringBuilder();
        boolean isNegative = num < 0;

        if (isNegative) {
            num = (byte) (-num);  // 转为正数来表示
        }

        // 获取正数的原码（符号位暂时设为 0）
        String binaryString = String.format("%7s", Integer.toBinaryString(num & 0x7F)).replace(' ', '0');
        StringBuilder onesComplement = new StringBuilder();

        // 负数时，需要反转所有位
        if (isNegative) {
            onesComplement.append("1");  // 符号位为 1
            for (char c : binaryString.toCharArray()) {
                onesComplement.append(c == '0' ? '1' : '0');  // 取反
            }
        } else {
            onesComplement.append("0");  // 符号位为 0
            onesComplement.append(binaryString);  // 正数原码不变
        }

        return onesComplement.toString();
    }

    // 获取补码
    public static String toBinaryStringTwosComplement(byte num) {
        StringBuilder binary = new StringBuilder();
        boolean isNegative = num < 0;

        if (isNegative) {
            num = (byte) (-num);  // 转为正数来表示
        }

        // 获取正数的原码（符号位暂时设为 0）
        String binaryString = String.format("%7s", Integer.toBinaryString(num & 0x7F)).replace(' ', '0');
        StringBuilder twosComplement = new StringBuilder();

        // 负数时，需要反转所有位并加 1
        if (isNegative) {
            twosComplement.append("1");  // 符号位为 1
            for (char c : binaryString.toCharArray()) {
                twosComplement.append(c == '0' ? '1' : '0');  // 取反
            }

            // 加 1 操作
            StringBuilder twosComplementWithOne = new StringBuilder();
            int carry = 1;  // 进位
            for (int i = twosComplement.length() - 1; i >= 0; i--) {
                if (twosComplement.charAt(i) == '0' && carry == 1) {
                    twosComplementWithOne.append('1');
                    carry = 0;
                } else if (twosComplement.charAt(i) == '1' && carry == 1) {
                    twosComplementWithOne.append('0');
                } else {
                    twosComplementWithOne.append(twosComplement.charAt(i));
                }
            }
            twosComplement = twosComplementWithOne.reverse();  // 翻转
        } else {
            twosComplement.append("0");  // 符号位为 0
            twosComplement.append(binaryString);  // 正数补码与原码一样
        }

        return twosComplement.toString();
    }
}
