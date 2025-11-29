package day11.Playgame;

public class Game {
    public static void isPlayGame(Player player){
        int rank=Integer.parseInt(player.getComputer().getMemory().substring(0,1));
        if("独立显卡".equals(player.getComputer().getGraphics())&&rank>=4){
            System.out.println(player.getName()+"有一台"+player.getComputer().getComputerName()+"电脑显卡是："+player.getComputer().getGraphics()
                    +",显存是:"+player.getComputer().getMemory()+",可以打英雄联盟");
        }
        else{
            System.out.println(player.getName()+"有一台"+player.getComputer().getComputerName()+"电脑显卡是："+player.getComputer().getGraphics()
                    +",显存是:"+player.getComputer().getMemory()+",不可以打英雄联盟");
        }
    }
}
