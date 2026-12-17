package controller;

import java.io.Serializable;

/**
 * ProfileBean - JavaBean representing a student profile.
 *
 * Based on Assignment 1's fields (name, studentId, program, email,
 * hobbies, intro) so the existing HTML form keeps working.
 * Private attributes + public getters/setters (Requirement 2).
 */
public class ProfileBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private String studentId;
    private String program;
    private String email;
    private String hobbies;   // stored as "Reading, Gaming"
    private String intro;

    /** No-arg constructor (required for a JavaBean). */
    public ProfileBean() {
    }

    public ProfileBean(String name, String studentId, String program,
                       String email, String hobbies, String intro) {
        this.name = name;
        this.studentId = studentId;
        this.program = program;
        this.email = email;
        this.hobbies = hobbies;
        this.intro = intro;
    }

    // ---------- getters ----------

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getProgram() {
        return program;
    }

    public String getEmail() {
        return email;
    }

    public String getHobbies() {
        return hobbies;
    }

    public String getIntro() {
        return intro;
    }

    // ---------- setters ----------

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setProgram(String program) {
        this.program = program;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setHobbies(String hobbies) {
        this.hobbies = hobbies;
    }

    public void setIntro(String intro) {
        this.intro = intro;
    }

    @Override
    public String toString() {
        return "ProfileBean{id=" + id
                + ", name='" + name + '\''
                + ", studentId='" + studentId + '\''
                + ", program='" + program + '\''
                + ", email='" + email + '\''
                + ", hobbies='" + hobbies + '\''
                + ", intro='" + intro + '\''
                + '}';
    }
}
