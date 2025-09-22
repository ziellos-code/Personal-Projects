package com.example.abhyudaya;

public class PersonalInfo {
    private int id;
    private String studentName;
    private String dateOfBirth;
    private String grade;
    private String phoneNo;
    private String schoolName;
    private String schoolAddress1;
    private String schoolAddress2;
    private String schoolAddress3;

    public PersonalInfo() {
    }

    public PersonalInfo(String studentName, String dateOfBirth, String grade,
                        String phoneNo, String schoolName, String schoolAddress1,
                        String schoolAddress2, String schoolAddress3) {
        this.studentName = studentName;
        this.dateOfBirth = dateOfBirth;
        this.grade = grade;
        this.phoneNo = phoneNo;
        this.schoolName = schoolName;
        this.schoolAddress1 = schoolAddress1;
        this.schoolAddress2 = schoolAddress2;
        this.schoolAddress3 = schoolAddress3;
    }

    public PersonalInfo(int id, String studentName, String dateOfBirth,
                        String grade, String phoneNo, String schoolName, String schoolAddress1,
                        String schoolAddress2, String schoolAddress3) {
        this.id = id;
        this.studentName = studentName;
        this.dateOfBirth = dateOfBirth;
        this.grade = grade;
        this.phoneNo = phoneNo;
        this.schoolName = schoolName;
        this.schoolAddress1 = schoolAddress1;
        this.schoolAddress2 = schoolAddress2;
        this.schoolAddress3 = schoolAddress3;
    }

    @Override
    public String toString() {
        return "PersonalInfo{" +
                "id=" + id +
                ", studentName='" + studentName + '\'' +
                ", dateOfBirth='" + dateOfBirth + '\'' +
                ", grade='" + grade + '\'' +
                ", phoneNo='" + phoneNo + '\'' +
                ", schoolName='" + schoolName + '\'' +
                ", schoolAddress1='" + schoolAddress1 + '\'' +
                ", schoolAddress2='" + schoolAddress2 + '\'' +
                ", schoolAddress3='" + schoolAddress3 + '\'' +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public String getSchoolAddress1() {
        return schoolAddress1;
    }

    public void setSchoolAddress1(String schoolAddress1) {
        this.schoolAddress1 = schoolAddress1;
    }

    public String getSchoolAddress2() {
        return schoolAddress2;
    }

    public void setSchoolAddress2(String schoolAddress2) {
        this.schoolAddress2 = schoolAddress2;
    }

    public String getSchoolAddress3() {
        return schoolAddress3;
    }

    public void setSchoolAddress3(String schoolAddress3) {
        this.schoolAddress3 = schoolAddress3;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }
}
