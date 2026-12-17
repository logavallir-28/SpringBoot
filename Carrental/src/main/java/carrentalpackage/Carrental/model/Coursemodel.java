package carrentalpackage.Carrental.model;

import jakarta.persistence.*;

@Entity
@Table(name="studentcoursetable")
public class Coursemodel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int studentid;

    @Column(name="student_name")
    private String sname;
    @Column(name="sduration")
    private String courseduration;
    @Column(name="scoursename")
    private String coursename;
    @Column(name="scoursetime")
    private String coursetime;
    @Column(name="noofdays")
    private int days;
    @Column(name="sphoneno")
    private long phoneno;


    public int getStudentid() {
        return studentid;
    }

    public String getCourseduration() {
        return courseduration;
    }

    public void setCourseduration(String courseduration) {
        this.courseduration = courseduration;
    }

    public String getCoursename() {
        return coursename;
    }

    public void setCoursename(String coursename) {
        this.coursename = coursename;
    }

    public String getCoursetime() {
        return coursetime;
    }

    public void setCoursetime(String coursetime) {
        this.coursetime = coursetime;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public long getPhoneno() {
        return phoneno;
    }

    public void setPhoneno(long phoneno) {
        this.phoneno = phoneno;
    }

    public Coursemodel(String courseduration, String sname, long phoneno, int days, String coursetime, String coursename) {
        this.courseduration = courseduration;
        this.sname = sname;
        this.phoneno = phoneno;
        this.days = days;
        this.coursetime = coursetime;
        this.coursename = coursename;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public void setStudentid(int studentid) {
        this.studentid = studentid;
    }
}
