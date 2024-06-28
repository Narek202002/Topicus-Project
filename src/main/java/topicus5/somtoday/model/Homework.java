package topicus5.somtoday.model;

import java.sql.Time;
import java.sql.Date;
/**
 * Homework model.
 */
public class Homework {
    private String description;
    private int time_indication;
    private boolean is_cuttable;
    private int id;
    private int class_id;
    private String class_name;
    private Date due_date;
    private String status;
    private Date date;
    private Time time;
    private int partitions;
    private int studentHomeworkId;
    private boolean addedToCalendar;

    /**
     * Get the addedToCalendar status of the homework.
     * @return The addedToCalendar status of the homework.
     */
    public boolean isAddedToCalendar() {
        return addedToCalendar;
    }

    /**
     * Set the addedToCalendar status of the homework.
     * @param addedToCalendar The addedToCalendar status of the homework.
     */
    public void setAddedToCalendar(boolean addedToCalendar) {
        this.addedToCalendar = addedToCalendar;
    }
    /**
     * Get the studentHomeworkId of the homework.
     * @return The studentHomeworkId of the homework.
     */
    public int getStudentHomeworkId() {
        return studentHomeworkId;
    }
    /**
     * Set the studentHomeworkId of the homework.
     * @param studentHomeworkId The studentHomeworkId of the homework.
     */
    public void setStudentHomeworkId(int studentHomeworkId) {
        this.studentHomeworkId = studentHomeworkId;
    }
    /**
     * Get the partitions of the homework.
     * @return The partitions of the homework.
     */
    public int getPartitions() {
        return partitions;
    }
    /**
     * Set the partitions of the homework.
     * @param partitions The partitions of the homework.
     */
    public void setPartitions(int partitions) {
        this.partitions = partitions;
    }
    /**
     * Get the date of the homework.
     * @return The date of the homework.
     */
    public Date getDate() {
        return date;
    }
    /**
     * Set the date of the homework.
     * @param date The date of the homework.
     */
    public void setDate(java.sql.Date date) {
        this.date = date;
    }
    /**
     * Get the time of the homework.
     * @return The time of the homework.
     */
    public Time getTime() {
        return time;
    }
    /**
     * Set the time of the homework.
     * @param time The time of the homework.
     */

    public void setTime(Time time) {
        this.time = time;
    }

    /**
     * Get the cuttable status of the homework.
     * @return The cuttable status of the homework.
     */
    public boolean Iscuttable() {
        return is_cuttable;
    }

    /**
     * Get the status of the homework.
     * @return The status of the homework.
     */
    public String getStatus() {
        return status;
    }

    /**
     * Set the status of the homework.
     * @param status The status of the homework.
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Get the class_name of the homework.
     * @return The class_name of the homework.
     */
    public String getClass_name() {
        return class_name;
    }

    /**
     * Set the class_name of the homework.
     * @param class_name The class_name of the homework.
     */
    public void setClass_name(String class_name) {
        this.class_name = class_name;
    }

    /**
     * Get the id of the homework.
     * @return The id of the homework.
     */
    public int getId() {
        return id;
    }
    /**
     * Set the id of the homework.
     * @param id The id of the homework.
     */
    public void setId(int id) {
        this.id = id;
    }
    /**
     * Get the due date of the homework.
     *
     * @return The due date of the homework.
     */
    public java.sql.Date getDue_date() {
        return (java.sql.Date) due_date;
    }
    /**
     * Set the due date of the homework.
     * @param due_date The due date of the homework.
     */
    public void setDue_date(Date due_date) {
        this.due_date = due_date;
    }

    /**
     * Get the class id of the homework.
     * @return The class id of the homework.
     */
    public int getClass_id() {
        return class_id;
    }
    /**
     * Set the class id of the homework.
     * @param classId The lesson of the homework.
     */
    public void setClass_id(int classId) {
        this.class_id = classId;
    }

    public Homework(){}
    public Homework( String description, int time_indication, boolean is_cuttable){
        this.description = description;
        this.time_indication = time_indication;
        this.is_cuttable = is_cuttable;
    }

    /**
     * Get the description of the homework.
     * @return The description of the homework.
     */
    public String getDescription() {
        return description;
    }
    /**
     * Set the description of the homework.
     * @param description The description of the homework.
     */
    public void setDescription(String description) {
        this.description = description;
    }
    /**
     * Get the time indication of the homework.
     * @return The time indication of the homework.
     */
    public int getTime_indication() {
        return time_indication;
    }
    /**
     * Set the time indication of the homework.
     * @param time_indication The time indication of the homework.
     */
    public void setTime_indication(int time_indication) {
        this.time_indication = time_indication;
    }
    /**
     * Get the cuttable status of the homework.
     * @return The cuttable status of the homework.
     */
    public boolean getIs_cuttable() {
        return is_cuttable;
    }
    /**
     * Set the cuttable status of the homework.
     * @param is_cuttable The cuttable status of the homework.
     */
    public void setIs_cuttable(boolean is_cuttable) {
        this.is_cuttable = is_cuttable;
    }
}
