package day15.Demo;

public enum EnumTest {
    IN(1,"Windows操作系统"),OUT(2,"Linux操作系统");
    private int index;
    private String name;
    private EnumTest(int index, String name) {
        this.index = index;
        this.name = name;
    }

    @Override
    public String toString() {
        return "EnumTest{" +
                "index=" + index +
                ", name='" + name + '\'' +
                '}';
    }
}
