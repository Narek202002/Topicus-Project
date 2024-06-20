package topicus5.somtoday.model;

public class Homework {
    private String description;
    private int time_indication;
    private boolean is_cuttable;

    public String getLesson() {
        return lesson;
    }

    public void setLesson(String lesson) {
        this.lesson = lesson;
    }

    private String lesson;

    public Homework(){}
    public Homework( String description, int time_indication, boolean is_cuttable){
        this.description = description;
        this.time_indication = time_indication;
        this.is_cuttable = is_cuttable;
    }



    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getTime_indication() {
        return time_indication;
    }

    public void setTime_indication(int time_indication) {
        this.time_indication = time_indication;
    }

    public boolean getIs_cuttable() {
        return is_cuttable;
    }

    public void setIs_cuttable(boolean is_cuttable) {
        this.is_cuttable = is_cuttable;
    }
}
