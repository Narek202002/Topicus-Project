package model.student;

import model.calendar.*;
import model.person.*;

public class Student {
    private long id;
    private Calendar calendar;
    private Person person;

    public Student(Calendar calendar, Person person){
        this.calendar = calendar;
        this.person = person;

    }

    public Calendar getCalendar() {
        return calendar;
    }

    public void setCalendar(Calendar calendar) {
        this.calendar = calendar;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}
