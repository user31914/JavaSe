package day13.CloneTiger;

public class TestMethod {
    public static void main(String[] args) throws CloneNotSupportedException {
        //1、动物园丢失一只老虎，身长1.5米，体重300千克，
        // 为了应对上级检查，必须找到一只身长体重相同的老虎，否则无法通过上级检查。
        //提示：使用克隆方法，对当前对象进行克隆。重写equals和hashCode方法，使用equals进行比较，
        // 并重写toString方法，显示老虎的相关属性
        Tiger tiger = new Tiger(300,1.5);
        System.out.print("丢失的老虎相关属性为：");
        System.out.println(tiger.toString());
        System.out.print("克隆的老虎相关属性为：");
        Tiger cloneTiger=(Tiger) tiger.clone();
        if(cloneTiger.equals(tiger)){
            System.out.println(cloneTiger);
        }
    }
}
