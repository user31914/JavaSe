package day11.Playgame;

public class Computer {
    private String computerName;
    private String Graphics;//显卡
    private String Memory;//显存

    public Computer() {
    }

    public Computer(String computerName, String graphics, String memory) {
        this.computerName = computerName;
        Graphics = graphics;
        Memory = memory;
    }

    public String getComputerName() {
        return computerName;
    }

    public void setComputerName(String computerName) {
        this.computerName = computerName;
    }

    public String getGraphics() {
        return Graphics;
    }

    public void setGraphics(String graphics) {
        Graphics = graphics;
    }

    public String getMemory() {
        return Memory;
    }

    public void setMemory(String memory) {
        Memory = memory;
    }
}
