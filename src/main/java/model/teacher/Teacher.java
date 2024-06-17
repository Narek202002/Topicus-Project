package model.teacher;

import model.calendar.*;
import model.person.*;

public class Teacher {
    private long id;
    private Calendar calendar;
    private Person person;

    public Teacher(Person person, Calendar calendar){
        this.person = person;
        this.calendar = calendar;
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
