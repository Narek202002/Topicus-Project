package model.classes;

import model.teacher.*;

public class Class {
    private String student_id;
    private Teacher teacher;

    public Class(Teacher teacher){
        this.teacher = teacher;
    }
}
