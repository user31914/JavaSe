package day11.Library;

public class LibraryCard {
    String color;
    String grade;

    public LibraryCard() {
    }

    public LibraryCard(String color, String grade) {
        this.color = color;
        this.grade = grade;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }
}
