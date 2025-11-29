package day19.HomeWork2;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class GetSubjectScore {
    public static void getSubjectScore(List<Student> students, String subject) {
        if("语文".equals(subject)){
            int studentCount=0;
            int subjectScore=0;
            BigDecimal bd=new BigDecimal(0);
            for (Student s : students) {
                studentCount++;
                subjectScore+=s.getChineseScore();
                bd=new BigDecimal(subjectScore).divide(new BigDecimal(studentCount),2, RoundingMode.UP);
            }
            System.out.println(studentCount+"人语文学科的总成绩是:"+subjectScore+",语文平均成绩是:"+bd);
        }
        else if("数学".equals(subject)){
            int studentCount=0;
            int subjectScore=0;
            BigDecimal bd=new BigDecimal(0);
            for (Student s : students) {
                studentCount++;
                subjectScore+=s.getMathScore();
                bd=new BigDecimal(subjectScore).divide(new BigDecimal(studentCount),2,RoundingMode.UP);
            }
            System.out.println(studentCount+"人数学学科的总成绩是:"+subjectScore+",数学平均成绩是:"+bd);
        }
        else if("英语".equals(subject)){
            int studentCount=0;
            int subjectScore=0;
            BigDecimal bd=new BigDecimal(0);
            for (Student s : students) {
                studentCount++;
                subjectScore+=s.getEnglishScore();
                bd=new BigDecimal(subjectScore).divide(new BigDecimal(studentCount),2,RoundingMode.UP);
            }
            System.out.println(studentCount+"人英语学科的总成绩是:"+subjectScore+",英语平均成绩是:"+bd);

        }
        else if("地理".equals(subject)){
            int studentCount=0;
            int subjectScore=0;
            BigDecimal bd=new BigDecimal(0);
            for (Student s : students) {
                studentCount++;
                subjectScore+=s.getGeographyScore();
                bd=new BigDecimal(subjectScore).divide(new BigDecimal(studentCount),2,RoundingMode.UP);
            }
            System.out.println(studentCount+"人地理学科的总成绩是:"+subjectScore+",地理平均成绩是:"+bd);

        }
        else{
            System.out.println("没有该学科!");
        }
    }
}
