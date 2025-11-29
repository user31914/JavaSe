package day19.HomeWork2;

public class Student {
        private String name;
        private int chineseScore;
        private int mathScore;
        private int englishScore;
        private int geographyScore;
        private int totalSubject;
    public Student() {
    }

    public Student(String name, int chineseScore, int mathScore, int englishScore, int geographyScore, int totalSubject) {
        this.name = name;
        this.chineseScore = chineseScore;
        this.mathScore = mathScore;
        this.englishScore = englishScore;
        this.geographyScore = geographyScore;
        this.totalSubject = totalSubject;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getChineseScore() {
        return chineseScore;
    }

    public void setChineseScore(int chineseScore) {
        this.chineseScore = chineseScore;
    }

    public int getMathScore() {
        return mathScore;
    }

    public void setMathScore(int mathScore) {
        this.mathScore = mathScore;
    }

    public int getEnglishScore() {
        return englishScore;
    }

    public void setEnglishScore(int englishScore) {
        this.englishScore = englishScore;
    }

    public int getGeographyScore() {
        return geographyScore;
    }

    public void setGeographyScore(int geographyScore) {
        this.geographyScore = geographyScore;
    }

    public int getTotalSubject() {
        return totalSubject;
    }

    public void setTotalSubject(int totalSubject) {
        this.totalSubject = totalSubject;
    }

    @Override
    public String toString() {
        return
                "名字为:" + name +
                ", 语文成绩为:" + chineseScore +
                ", 数学成绩为:" + mathScore +
                ", 英语成绩为:" + englishScore +
                ", 地理成绩为:" + geographyScore +
                ", 总学科为:" + totalSubject ;
    }
}
