package topicus5.somtoday.model;
/**
 * User model.
 */
public class User {
    private String email;
    private String password;
    private String role;
    private String firstName;
    private String lastName;
    private int id;

    /**
     * Get the id of the user.
     * @return The id of the user.
     */
    public int getId() {
        return id;
    }

    /**
     * Set the id of the user.
     * @param id The id of the user.
     */
    public void setId(int id) {
        this.id = id;
    }
    /**
     * Get the first name of the user.
     * @return The first name of the user.
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Set the first name of the user.
     * @param firstName The first name of the user.
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Get the last name of the user.
     * @return The last name of the user.
     */
    public String getLastName() {
        return lastName;
    }
    /**
     * Set the last name of the user.
     * @param lastName The last name of the user.
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    /**
     * Get the email of the user.
     * @return The email of the user.
     */
    public String getEmail() {
        return email;
    }
    /**
     * Set the email of the user.
     * @param email The email of the user.
     */
    public void setEmail(String email) {
        this.email = email;
    }
    /**
     * Get the password of the user.
     * @return The password of the user.
     */
    public String getPassword() {
        return password;
    }
    /**
     * Set the password of the user.
     * @param password The password of the user.
     */
    public void setPassword(String password) {
        this.password = password;
    }
    /**
     * Get the role of the user.
     * @return The role of the user.
     */
    public String getRole() {
        return role;
    }
    /**
     * Set the role of the user.
     * @param role The role of the user.
     */
    public void setRole(String role) {
        this.role = role;
    }
}
