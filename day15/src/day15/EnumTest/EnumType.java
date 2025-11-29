package day15.EnumTest;

public enum EnumType {
    WINDOWS("windows操作系统"),LINUX("linux操作系统");
    private String name;
    private EnumType(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name ;
    }
}
