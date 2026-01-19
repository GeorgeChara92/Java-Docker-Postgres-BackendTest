package com.example.spring_boot;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Student {
    public int id;
    public String fname;
    public String sname;


    @GetMapping("/get_user")
    public String getStudent(){
        Student student = new Student(1,"George","Charalambous");
        return "Student: " + student.getFname() + " "+ student.getSname();
    }

    public Student() {
    }

    public Student(int id, String fname, String sname) {
        this.id = id;
        this.fname = fname;
        this.sname = sname;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFname() {
        return fname;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", fname='" + fname + '\'' +
                ", sname='" + sname + '\'' +
                '}';
    }
}
