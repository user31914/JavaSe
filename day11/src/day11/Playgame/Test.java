package day11.Playgame;

public class Test {
    public static void main(String[] args) {
        Computer computer = new Computer("惠普","独立显卡","4G");
        Player player=new Player("李白",computer);
        Game.isPlayGame(player);
    }
}
