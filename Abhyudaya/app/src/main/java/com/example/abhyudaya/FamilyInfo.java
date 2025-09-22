package com.example.abhyudaya;

public class FamilyInfo {
    private int familyId;
    private String fatherName;
    private String motherName;
    private String fatherOccupation;
    private String motherOccupation;
    private String fatherPhone;
    private String motherPhone;
    private int noOfSiblings;
    private int noOfFamilyMembers;
    private int studentId;

    public FamilyInfo(String fatherName, String motherName, String fatherOccupation,
                      String motherOccupation, String fatherPhone, String motherPhone,
                      int noOfSiblings, int noOfFamilyMembers, int studentId) {
        this.fatherName = fatherName;
        this.motherName = motherName;
        this.fatherOccupation = fatherOccupation;
        this.motherOccupation = motherOccupation;
        this.fatherPhone = fatherPhone;
        this.motherPhone = motherPhone;
        this.noOfSiblings = noOfSiblings;
        this.noOfFamilyMembers = noOfFamilyMembers;
        this.studentId = studentId;
    }

    public FamilyInfo(int familyId, String fatherName, String motherName,
                      String fatherOccupation, String motherOccupation, String fatherPhone,
                      String motherPhone, int noOfSiblings, int noOfFamilyMembers, int studentId) {
        this.familyId = familyId;
        this.fatherName = fatherName;
        this.motherName = motherName;
        this.fatherOccupation = fatherOccupation;
        this.motherOccupation = motherOccupation;
        this.fatherPhone = fatherPhone;
        this.motherPhone = motherPhone;
        this.noOfSiblings = noOfSiblings;
        this.noOfFamilyMembers = noOfFamilyMembers;
        this.studentId = studentId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getFamilyId() {
        return familyId;
    }

    public void setFamilyId(int familyId) {
        this.familyId = familyId;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public String getMotherName() {
        return motherName;
    }

    public void setMotherName(String motherName) {
        this.motherName = motherName;
    }

    public String getFatherOccupation() {
        return fatherOccupation;
    }

    public void setFatherOccupation(String fatherOccupation) {
        this.fatherOccupation = fatherOccupation;
    }

    public String getMotherOccupation() {
        return motherOccupation;
    }

    public void setMotherOccupation(String motherOccupation) {
        this.motherOccupation = motherOccupation;
    }

    public String getFatherPhone() {
        return fatherPhone;
    }

    public void setFatherPhone(String fatherPhone) {
        this.fatherPhone = fatherPhone;
    }

    public String getMotherPhone() {
        return motherPhone;
    }

    public void setMotherPhone(String motherPhone) {
        this.motherPhone = motherPhone;
    }

    public int getNoOfSiblings() {
        return noOfSiblings;
    }

    public void setNoOfSiblings(int noOfSiblings) {
        this.noOfSiblings = noOfSiblings;
    }

    public int getNoOfFamilyMembers() {
        return noOfFamilyMembers;
    }

    public void setNoOfFamilyMembers(int noOfFamilyMembers) {
        this.noOfFamilyMembers = noOfFamilyMembers;
    }
}


