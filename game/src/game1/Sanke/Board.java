package game1.Sanke;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.LinkedList;
import java.util.Random;

public class Board extends JPanel implements ActionListener {

    private final int TILE_SIZE = 25; // 每个方格的大小
    private final int WIDTH = 800 / TILE_SIZE; // 游戏区域宽度
    private final int HEIGHT = 600 / TILE_SIZE; // 游戏区域高度

    private final Color[] POINT_COLORS ={Color.GREEN,Color.YELLOW,Color.RED,Color.PINK,Color.BLUE};
    private LinkedList<Point> snake; // 蛇的身体
    private Point food; // 食物位置
    private int direction; // 蛇的移动方向
    private boolean gameOver;
    private int score;

    private Timer timer;
    private boolean paused;

    public void paint(Graphics g) {
        super.paint(g);

        // 设置字体为支持中文的字体
        Font font = new Font("微软雅黑", Font.BOLD, 30); // 使用微软雅黑字体
        g.setFont(font);

        // 绘制中文字符串
        g.drawString("上下左右控制方向! 按空格重启 ，Enter暂停/恢复", 100, 500);
    }

    public Board() {
        paused = false;
        Font font = new Font("微软雅黑", Font.BOLD, 30); // 使用微软雅黑字体
        this.setFont(font);
        this.setFocusable(true);
        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {

                if (gameOver) {
                    if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                        timer.stop(); // 停止游戏
                        restartGame(); // 按空格重启游戏
                    }

                } else {
                    switch (e.getKeyCode()) {
                        case KeyEvent.VK_UP:
                            if (direction != 2) direction = 0;
                            break;
                        case KeyEvent.VK_RIGHT:
                            if (direction != 3) direction = 1;
                            break;
                        case KeyEvent.VK_DOWN:
                            if (direction != 0) direction = 2;
                            break;
                        case KeyEvent.VK_LEFT:
                            if (direction != 1) direction = 3;
                            break;
                        case KeyEvent.VK_ENTER:
                            togglePause();
                    }
                }
            }
        });
    }

    private void togglePause() {
        paused = !paused;
        if (paused) {
            timer.stop(); // 暂停计时器
        } else {
            timer.start(); // 恢复计时器
        }
        repaint(); // 重新绘制界面以显示暂停状态
    }

    public void startGame() {
        paused = false;
        snake = new LinkedList<>();
        snake.add(new Point(WIDTH / 2, HEIGHT / 2)); // 初始位置
        direction = 1; // 初始方向：右
        spawnFood();
        score = 0;
        gameOver = false;

        timer = new Timer(100, this); // 每100ms刷新一次
        timer.start();
    }

    private void spawnFood() {
        Random rand = new Random();
        food = new Point(rand.nextInt(WIDTH), rand.nextInt(HEIGHT));
    }

    private void moveSnake() {
        Point head = snake.getFirst();
        Point newHead = null;

        switch (direction) {
            case 0: newHead = new Point(head.x, head.y - 1); break; // 上
            case 1: newHead = new Point(head.x + 1, head.y); break; // 右
            case 2: newHead = new Point(head.x, head.y + 1); break; // 下
            case 3: newHead = new Point(head.x - 1, head.y); break; // 左
        }

        // 检测是否撞墙或自己
        if (newHead.x < 0 || newHead.x >= WIDTH || newHead.y < 0 || newHead.y >= HEIGHT || snake.contains(newHead)) {
            gameOver = true;
            timer.stop(); // 停止游戏
            return;
        }

        snake.addFirst(newHead);

        // 检测是否吃到食物
        if (newHead.equals(food)) {
            score += 10;
            spawnFood(); // 重新生成食物
        } else {
            snake.removeLast(); // 移除蛇尾
        }
    }

    private void restartGame() {
        startGame();
        repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println(gameOver+"-----========================="+paused);
        if (!gameOver ) {
            moveSnake();
            repaint();
        } else {
            repaint(); // 重新绘制以显示游戏结束状态
        }
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);
        // 设置字体为支持中文的字体
        Font font = new Font("微软雅黑", Font.BOLD, 30); // 使用微软雅黑字体
        g.setFont(font);
        // 绘制背景
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, 800, 600);



        // 绘制食物
        g.setColor(Color.RED);
        g.fillRect(food.x * TILE_SIZE, food.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);

        // 绘制分数
        g.setColor(Color.WHITE);

        g.drawString("分数: " + score, 10, 30);

        // 游戏结束时显示
        if (gameOver) {

            g.setColor(Color.WHITE);
            g.drawString("游戏结束! 按空格重启", 250, 300);

        }


        // 游戏暂停时显示
        if (paused) {

            g.setColor(Color.WHITE);
            g.drawString("游戏暂停! 按ESC键恢复", 250, 300);

        }

        // 绘制蛇
        int i=1;
        for (Point p : snake) {
            i++;
            g.setColor(POINT_COLORS[i%POINT_COLORS.length]);
            g.fillRect(p.x * TILE_SIZE, p.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
        }
    }
}

