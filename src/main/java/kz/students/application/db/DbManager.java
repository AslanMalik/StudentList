package kz.students.application.db;

import kz.students.application.entity.Student;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class DbManager {
    private static int id = 1;
    @Getter
    private static ArrayList<Student> list = new ArrayList<>();

    static {
        addStudent(new Student(1,"Ilyas","Zhuanyshev",88, "a"));
        addStudent(new Student(1,"Serik","Erikov",91, "a"));
        addStudent(new Student(1,"Erik","Serikov",65, "a"));
        addStudent(new Student(1,"Nurzhan","Bolatov",48, "a"));
        addStudent(new Student(1,"Partick","Zuckerberg",100, "a"));
        addStudent(new Student(1,"Sabina","Assetova",33, "a"));
        addStudent(new Student(1,"Madina","Adletova",77, "a"));
        addStudent(new Student(1,"Karina","Serzhanova",51, "a"));
    }

    public static void addStudent(Student s) {
        s.setId(id);
        id++;

        if(s.getExam() >= 90) s.setMark("A");
        else if(s.getExam() >= 75 && s.getExam() < 90) s.setMark("B");
        else if(s.getExam() >= 60 && s.getExam() < 75) s.setMark("C");
        else if(s.getExam() >= 50 && s.getExam() < 60) s.setMark("D");
        else s.setMark("F");
        list.add(s);
    }

    public static ArrayList<Student> getStudents() {
        return list;
    }


}
