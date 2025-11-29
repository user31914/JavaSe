package day09.Homework1;

public class Department {
    //税务局对车船使用税收税标准如下
    //(1)1.0升(含)以下360元
    //(2)1.0升以上至1.6升(含)420元
    //(3)1.6升以上至2.0升(含)540元
    //(4)2.0升以上至2.5升(含)800元
    //(5)2.5升以上至3.0升(含)1800元
    //(6)3.0升以上至4.0升(含)2800元
    //(7)4.0升以上3600元

    public static void calTax(Car[] cars){
     int sum=0;//计数器
        for(int i=0;i<cars.length;i++){
            if(cars[i].getLitre()<=1.0){
                sum+=360;
                System.out.println(cars[i].getBrand()+"汽车应交360元");
            }
            else if(cars[i].getLitre()<=1.6&&cars[i].getLitre()>1.0){
                sum+=420;
                System.out.println(cars[i].getBrand()+"汽车应交420元");
            }
            else if(cars[i].getLitre()<=2.0&&cars[i].getLitre()>1.6){
                sum+=540;
                System.out.println(cars[i].getBrand()+"汽车应交540元");
            }
            else if(cars[i].getLitre()<=2.5&&cars[i].getLitre()>2.0){
                sum+=800;
                System.out.println(cars[i].getBrand()+"汽车应交800元");
            }
            else if(cars[i].getLitre()<=3.0&&cars[i].getLitre()>2.5){
                sum+=1800;
                System.out.println(cars[i].getBrand()+"汽车应交1800元");
            }
            else if(cars[i].getLitre()<=4.0&&cars[i].getLitre()>3.0){
                sum+=2800;
                System.out.println(cars[i].getBrand()+"汽车应交2800元");
            }
            else if(cars[i].getLitre()>4.0){
                sum+=3600;
                System.out.println(cars[i].getBrand()+"汽车应交3600元");
            }
            else{
                System.out.println("升数不符合纳税区间！");
            }
        }
        System.out.println("税务局总收金额为:"+sum+"元");
    }
}
