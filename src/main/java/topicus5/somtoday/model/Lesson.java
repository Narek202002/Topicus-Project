package topicus5.somtoday.model;

import java.sql.Date;
import java.sql.Time;
/**
 * Lesson model.
 */
public class Lesson {
    private int id;
    private int class_id;
    private Date date;
    private Time start_time;
    private int duration;
    private String class_name;

    /**
     * Get the class name of the lesson.
     * @return The class name of the lesson.
     */
    public String getClassName() {
        return class_name;
    }
    /**
     * Set the class name of the lesson.
     * @param class_name The class name of the lesson.
     */
    public void setClassName(String class_name) {
        this.class_name = class_name;
    }

    /**
     * Get the id of the lesson.
     * @return The id of the lesson.
     */
    public int getId() {
        return id;
    }
    /**
     * Set the id of the lesson.
     * @param id The id of the lesson.
     */
    public void setId(int id) {
        this.id = id;
    }
    /**
     * Get the class id of the lesson.
     * @return The class id of the lesson.
     */
    public int getClass_id() {
        return class_id;
    }
    /**
     * Set the class id of the lesson.
     * @param class_id The class id of the lesson.
     */
    public void setClass_id(int class_id) {
        this.class_id = class_id;
    }
    /**
     * Get the date of the lesson.
     * @return The date of the lesson.
     */
    public Date getDate() {
        return date;
    }
    /**
     * Set the date of the lesson.
     * @param date The date of the lesson.
     */
    public void setDate(Date date) {
        this.date = date;
    }
    /**
     * Get the start time of the lesson.
     * @return The start time of the lesson.
     */
    public Time getStart_time() {
        return start_time;
    }
    /**
     * Set the start time of the lesson.
     * @param start_time The start time of the lesson.
     */
    public void setStart_time(Time start_time) {
        this.start_time = start_time;
    }
    /**
     * Get the duration of the lesson.
     * @return The duration of the lesson.
     */
    public int getDuration() {
        return duration;
    }
    /**
     * Set the duration of the lesson.
     * @param duration The duration of the lesson.
     */
    public void setDuration(int duration) {
        this.duration = duration;
    }
}
