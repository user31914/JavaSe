package com.coder.test;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ResourceBundle;

public class CreateClass {
    public static void main(String[] args) throws Exception {
        //createClass();
        //获取properties文件中的值
        ResourceBundle rb = ResourceBundle.getBundle("value");
        String nameValue = rb.getString("name.value");
        String ageValue = rb.getString("age.value");
        String genderValue = rb.getString("gender.value");

        //将值赋给用反射机制创建的对象
        Class<Student> clazz = Student.class;
        Constructor<Student> constructor = clazz.getDeclaredConstructor();
        Student student = constructor.newInstance();
        Field name = clazz.getDeclaredField("name");
        name.setAccessible(true);
        name.set(student, nameValue);
        Field age = clazz.getDeclaredField("age");
        age.setAccessible(true);
        age.set(student, Integer.parseInt(ageValue));
        Field gender = clazz.getDeclaredField("gender");
        gender.setAccessible(true);
        gender.set(student, genderValue);

        Method toString = clazz.getDeclaredMethod("toString");
        Object invoke = toString.invoke(student);
        System.out.println(invoke);


    }

    public static void createClass() throws IOException {
        ResourceBundle rb = ResourceBundle.getBundle("config");
        String className = rb.getString("class.name");
        String parameter = rb.getString("property.names");
        String type = rb.getString("property.types");
        String[] parameters = parameter.split(",");
        String[] types = type.split(",");
        String packageName = className.substring(0, className.lastIndexOf("."));
        className = className.substring(className.lastIndexOf(".") + 1);
        StringBuffer sb = new StringBuffer();
        sb.append("package\t").append(packageName).append(";").append("\n").append("\n");
        sb.append("public ").append("class ").append(className).append("{").append("\n");
        StringBuffer sb1 = new StringBuffer();
        for (int i = 0; i < parameters.length; i++) {
            sb1.append("\tprivate ").append(types[i] + " ").append(parameters[i]).append(";\n");
        }
        sb.append(sb1);
        sb.append("\n").append("\tpublic ").append(className).append("() ")
                .append("{\n").append("\n").append("\t}").append("\n");
        sb.append("\t").append("public ").append(className).append("(");
        StringBuffer sb2 = new StringBuffer();
        for (int i = 0; i < parameters.length; i++) {

            sb2.append(types[i] + " ").append(parameters[i]).append(",");

        }
        sb2.deleteCharAt(sb2.length() - 1).append(") ").append("{").append("\n");
        sb.append(sb2);
        for (int i = 0; i < parameters.length; i++) {
            sb.append("\t\t").append("this.").append(parameters[i]).
                    append(" = ").append(parameters[i]).append(";\n");
        }
        sb.append("\t").append("}\n").append("\n");
        sb.append("\t").append("public ").append(types[0] + " ")
                .append("getName() ").append("{").append("\n\t\t")
                .append("return ").append(parameters[0]).append(";\n").append("\t}").append("\n").append("\n");
        sb.append("\t").append("public ").append("void ").append("setName(")
                .append(types[0] + " ").append(parameters[0]).append(") {").append("\n")
                .append("\t\t").append("this.").append(parameters[0]).append(" = ").append(parameters[0]).append(";").append("\n").append("\t}").append("\n").append("\n");
        sb.append("\t").append("public ").append(types[1] + " ")
                .append("getAge() ").append("{").append("\n\t\t")
                .append("return ").append(parameters[1]).append(";\n").append("\t}").append("\n").append("\n");
        sb.append("\t").append("public ").append("void ").append("setAge(")
                .append(types[1] + " ").append(parameters[1]).append(") {").append("\n")
                .append("\t\t").append("this.").append(parameters[1]).append(" = ").append(parameters[1]).append(";").append("\n").append("\t}").append("\n").append("\n");
        sb.append("\t").append("public ").append(types[2] + " ")
                .append("getGender() ").append("{").append("\n\t\t")
                .append("return ").append(parameters[2]).append(";\n").append("\t}").append("\n").append("\n");
        sb.append("\t").append("public ").append("void ").append("setGender(")
                .append(types[2] + " ").append(parameters[2]).append(") {").append("\n")
                .append("\t\t").append("this.").append(parameters[2]).append(" = ").append(parameters[2]).append(";").append("\n").append("\t}").append("\n").append("\n");

        sb.append("\t").append("@Override").append("\n");
        sb.append("\t").append("public ").append("String ").append("toString() ")
                .append("{").append("\n\t\t").append("return ").append("\"").append("学生信息:").append("\"").append("+\n")
                .append("\t\t\t\t").append("\"").append("姓名:").append("\" ").append("+ ").append(parameters[0] + " +\n")
                .append("\t\t\t\t").append("\"").append(", 年龄:").append("\" ").append("+ ").append(parameters[1] + " +\n")
                .append("\t\t\t\t").append("\"").append(", 性别:").append("\" ").append("+ ").append(parameters[2]).append(";").append("\n\t").append("}\n}");
        //System.out.println(sb);
        String dir = System.getProperty("user.dir");
        String string = packageName.replace(".", "\\");
        dir = dir + "\\day29\\src\\" + string;
        System.out.println(dir);
        //System.out.println(packageName);
        File file = new File(dir + "\\" + className + ".java");

        BufferedWriter bw = new BufferedWriter(new FileWriter(file));
        bw.write(sb.toString());
        bw.close();
    }
}
