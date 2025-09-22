package com.example.abhyudaya;

public class AdditionalInfo {
    private int additionalInfoId;
    private int fatherIncome;
    private int motherIncome;
    private String homeAddress1;
    private String homeAddress2;
    private String homeAddress3;
    private int schoolAnnualFee;
    private String scholarshipAvailedDate;
    private int studentId;

    public AdditionalInfo(int fatherIncome, int motherIncome, String homeAddress1,
                          String homeAddress2, String homeAddress3, int schoolAnnualFee,
                          String scholarshipAvailedDate, int studentId) {
        this.fatherIncome = fatherIncome;
        this.motherIncome = motherIncome;
        this.homeAddress1 = homeAddress1;
        this.homeAddress2 = homeAddress2;
        this.homeAddress3 = homeAddress3;
        this.schoolAnnualFee = schoolAnnualFee;
        this.scholarshipAvailedDate = scholarshipAvailedDate;
        this.studentId = studentId;
    }

    public AdditionalInfo(int additionalInfoId, int fatherIncome, int motherIncome,
                          String homeAddress1, String homeAddress2, String homeAddress3,
                          int schoolAnnualFee, String scholarshipAvailedDate, int studentId) {
        this.additionalInfoId = additionalInfoId;
        this.fatherIncome = fatherIncome;
        this.motherIncome = motherIncome;
        this.homeAddress1 = homeAddress1;
        this.homeAddress2 = homeAddress2;
        this.homeAddress3 = homeAddress3;
        this.schoolAnnualFee = schoolAnnualFee;
        this.scholarshipAvailedDate = scholarshipAvailedDate;
        this.studentId = studentId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getAdditionalInfoId() {
        return additionalInfoId;
    }

    public void setAdditionalInfoId(int additionalInfoId) {
        this.additionalInfoId = additionalInfoId;
    }

    public int getFatherIncome() {
        return fatherIncome;
    }

    public void setFatherIncome(int fatherIncome) {
        this.fatherIncome = fatherIncome;
    }

    public int getMotherIncome() {
        return motherIncome;
    }

    public void setMotherIncome(int motherIncome) {
        this.motherIncome = motherIncome;
    }

    public String getHomeAddress1() {
        return homeAddress1;
    }

    public void setHomeAddress1(String homeAddress1) {
        this.homeAddress1 = homeAddress1;
    }

    public String getHomeAddress2() {
        return homeAddress2;
    }

    public void setHomeAddress2(String homeAddress2) {
        this.homeAddress2 = homeAddress2;
    }

    public String getHomeAddress3() {
        return homeAddress3;
    }

    public void setHomeAddress3(String homeAddress3) {
        this.homeAddress3 = homeAddress3;
    }

    public int getSchoolAnnualFee() {
        return schoolAnnualFee;
    }

    public void setSchoolAnnualFee(int schoolAnnualFee) {
        this.schoolAnnualFee = schoolAnnualFee;
    }

    public String getScholarshipAvailedDate() {
        return scholarshipAvailedDate;
    }

    public void setScholarshipAvailedDate(String scholarshipAvailedDate) {
        this.scholarshipAvailedDate = scholarshipAvailedDate;
    }
}


