package topicus5.somtoday.service;

import java.util.ArrayList;
import java.util.List;
import topicus5.somtoday.dao.HomeworkDAO;
import topicus5.somtoday.model.Homework;

public class SplitterService {
    private HomeworkDAO homeworkDAO = new HomeworkDAO();

    public Homework getHomeworkByID(int id){
        return homeworkDAO.findHomeworkByID(id);
    }

    public static List<Homework> splitHomework(int id, int parts){
        Homework homework = homeworkDAO.findHomeworkByID(id);

        if(parts <= 0 || homework.getTime_indication() <= 0) {
            throw new IllegalArgumentException("Invalid parts or time indication");
        }

        int totalDuration = homework.getTime_indication();
        int partDuration = totalDuration / parts;

        List<Homework> subHomeworks = new ArrayList<>();

        for(int i = 0; i < parts; i++){
            Homework hmwrk = new Homework(homework.getDescription(), partDuration,
                                          homework.getIs_cuttable());
            subHomeworks.add(hmwrk);
        }
        return subHomeworks;
    }
}
