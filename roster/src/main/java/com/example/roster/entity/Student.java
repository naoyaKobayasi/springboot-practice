package com.example.roster.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Student {

    private Long id;

    // 学籍番号
    @NotBlank(message = "入力してください")
    private String studentNo;

    // 氏名
    @NotBlank(message = "入力してください")
    @Size(max = 50, message = "50文字以内で入力してください")
    private String name;

    // フリガナ
    private String nameKana;

    // 学年
    private Integer grade;

    // 学科
    private String department;
    
    // メールアドレス
    private String email;

    public Student(){

    }

    public Student(String studentNo, String name, String nameKana, Integer grade, String department, String email){

        this.studentNo = studentNo;
        this.name = name;
        this.nameKana = nameKana;
        this.grade = grade;
        this.department = department;
        this.email = email;

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStudentNo() {
        return studentNo;
    }

    public void setStudentNo(String studentNo) {
        this.studentNo = studentNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNameKana() {
        return nameKana;
    }

    public void setNameKana(String nameKana) {
        this.nameKana = nameKana;
    }

    public Integer getGrade() {
        return grade;
    }

    public void setGrade(Integer grade) {
        this.grade = grade;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    
}
