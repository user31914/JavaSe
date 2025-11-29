package day08.HomeWork3;

public class TollSystem {


    public TollSystem() {
    }
    public  void calParkingFees(Car c){
        //小型车：1小时以内，收费8元
        //           超过1小时，每小时收费5元
        //   大型车：1小时以内，收费15元
        //           超过1小时，每小时收费8元

        int hour=getHour(c);
        String type=c.getBrand();
        if(type.equals("大型车")){
            if(hour<=1){
                System.out.println(type+"停车时间为"+hour+"小时收费为15元");
            }
            else{
                System.out.println(type+"停车时间为"+hour+"小时收费为"+(15+(hour-1)*8)+"元");
            }
        }
        else{
            if(hour<=1){
                System.out.println(type+"停车时间为"+hour+"小时收费为8元");
            }
            else{
                System.out.println(type+"停车时间为"+hour+"小时收费为"+(8+(hour-1)*5)+"元");
            }
        }
    }
    public  int getHour(Car c){
        int sumMinute=(c.getEndHour()-c.getStartHour())*60+(c.getEndMinute()-c.getStartMinute());
        int x=sumMinute/60;
        int y=sumMinute%60;
        if(y!=0){
            x+=1;
        }
        return x;
    }

}
