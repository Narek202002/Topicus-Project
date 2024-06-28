package topicus5.somtoday.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Class model.
 */
public class Class {
    private String name;
    private int teacher_id;
    private int class_id;
    private List<User> students;

    /**
     * get the students of the class.
     * @return The students of the class.
     */
    public List<User> getStudents() {
        return students;
    }

    /**
     * Set the students of the class.
     * @param students The students of the class.
     */
    public void setStudents(List<User> students) {
        this.students = students;
    }

    /**
     * Add a student to the class.
     * @param student The student to add.
     */
    public void addStudent(User student) {
        students.add(student);
    }
    /**
     * Get the id of the class.
     * @return The id of the class.
     */
    public int getId() {
        return class_id;
    }

    /**
     * Set the id of the class.
     * @param class_id The id of the class.
     */
    public void setId(int class_id) {
        this.class_id = class_id;
    }

    /**
     * Get the name of the class.
     * @return The name of the class.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the class.
     * @param name The name of the class.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the teacher id.
     * @return The teacher id.
     */
    public int getTeacher_id() {
        return teacher_id;
    }

    /**
     * Set the teacher id.
     * @param teacher_id The teacher id.
     */
    public void setTeacher_id(int teacher_id) {
        this.teacher_id = teacher_id;
    }
}
