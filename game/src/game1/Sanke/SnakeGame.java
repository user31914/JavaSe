package game1.Sanke;

import javax.swing.*;
import java.awt.*;
public class SnakeGame {
    public static void main(String[] args) {
        // 创建窗口

        JFrame frame = new JFrame("贪吃蛇游戏");
        Board board = new Board();
        board.setLayout(new BorderLayout());


        // 设置窗口参数
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(820, 640);
        // 设置面板的边框颜色为红色，边框宽度为 5 像素


        Font font = new Font("微软雅黑", Font.BOLD, 30);
        frame.setFont(font);
        frame.add(board);
        frame.setLocationRelativeTo(null); // 窗口居中
        frame.setVisible(true);

        // 启动游戏
        board.startGame();}
}




