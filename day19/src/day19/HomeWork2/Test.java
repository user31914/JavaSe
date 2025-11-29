package day19.HomeWork2;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<Student>();
        students.add(new Student("李白",98,70,60,95,4));
        students.add(new Student("杜甫",98,80,85,90,4));
        students.add(new Student("白居易",95,85,55,80,4));
        students.add(new Student("李商隐",90,50,58,70,4));
        System.out.println("-------------统计每名学生的总成绩和平均成绩:");
         getScore(students);
        System.out.println("-------------统计指定学科的总成绩和平均成绩:");
         GetSubjectScore.getSubjectScore(students,"语文");
        GetSubjectScore.getSubjectScore(students,"数学");
        GetSubjectScore.getSubjectScore(students,"英语");
        GetSubjectScore.getSubjectScore(students,"地理");
        System.out.println("----------------------------统计挂科人数:");
        List<Student> tempStudent =students;
       FailCourse. getFailCourseCount(students);
        System.out.println("-------将所有不及格分数提升10%后的挂科人数为：");
        FailCourse. getFailCourseCount(FailCourse.getFailCourseCount2(students));
        System.out.println("-------------------显示所有学生的成绩表:");
        for (Student student : tempStudent) {
            System.out.println(student);
        }
    }
    public static void getScore(List<Student> students) {
        for (Student student : students) {
            int sumScore = student.getChineseScore()+student.getEnglishScore()+student.getMathScore()+student.getGeographyScore();
            BigDecimal score=new BigDecimal(sumScore).divide(new BigDecimal(student.getTotalSubject()),2, RoundingMode.UP);
            System.out.println(student.getName()+"的总成绩是:"+sumScore+",平均成绩是:"+score);
        }
    }


}
