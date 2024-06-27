package topicus5.somtoday.model;

import java.util.Date;

public class Homework {
    private String description;
    private int time_indication;
    private boolean is_cuttable;
    private int id;
    private int class_id;
    private String class_name;
    private Date due_date;
    private String status;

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
     * @return The due date of the homework.
     */
    public Date getDue_date() {
        return due_date;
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
