package day11.Library;

public class Student {
    private String name;
    private LibraryCard lc;
    public void borrowBook(){

    }
    public Student() {
    }

    public Student(String name, LibraryCard lc) {
        this.name = name;
        this.lc = lc;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LibraryCard getLc() {
        return lc;
    }

    public void setLc(LibraryCard lc) {
        this.lc = lc;
    }
}
