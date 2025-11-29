package day15.EnumTest;

public class GetOSName {
    public static void main(String[] args) {
        //2、获取用户操作系统名称，使用switch和枚举类型判断，
        // 如果是window操作系统，给用户推荐IE浏览器，如果是Linux系统，给用户推荐Chrome浏览器
        String osName = System.getProperty("os.name");
        System.out.print("用户使用"+osName);
        osName = osName.split(" ")[0].toUpperCase();
        EnumType en = EnumType.valueOf(osName);
        switch (en) {
            case WINDOWS:
                System.out.println( ",推荐IE浏览器");
                break;
            case LINUX:
                System.out.println(",推荐Chrome浏览器");
                break;

        }
    }
}
