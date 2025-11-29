package day19.HomeWork2;

import java.util.List;

public class FailCourse {
    public static void getFailCourseCount(List<Student> students) {
        int count = 0;
        for (Student s : students) {
            if(s.getChineseScore()<60||s.getEnglishScore()<60||s.getMathScore()<60||s.getGeographyScore()<60){
                count++;
            }
        }
        System.out.println("挂科人数有"+count+"人");
    }
    public static List<Student> getFailCourseCount2(List<Student> students) {

        for (Student s : students) {
            if(s.getChineseScore()<60){
                s.setChineseScore(s.getEnglishScore()+s.getChineseScore()/10);
            }
            if(s.getMathScore()<60){
                s.setMathScore(s.getMathScore()+s.getMathScore()/10);

            }
            if(s.getEnglishScore()<60){
                s.setEnglishScore(s.getEnglishScore()+s.getEnglishScore()/10);
            }
            if(s.getGeographyScore()<60){
                s.setGeographyScore(s.getGeographyScore()+s.getGeographyScore()/10);
            }
        }
        return students;
    }
}
