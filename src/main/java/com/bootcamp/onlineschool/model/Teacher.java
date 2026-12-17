package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.List;

public class Teacher {
    private String id ; 
    private String name ; 
    private String email ; 
    private String department ;
    private int yearsOfExperience ; 
    private List<Course> courses; 

    public Teacher(String id , String name , String email , String department , int yearsOfExperience){
        if(!email.contains("@"))
            throw new IllegalArgumentException("invalid email address");
        if(yearsOfExperience < 0 )
            throw new IllegalArgumentException("invalid years of experience");
        this.id = id ; 
        this.name = name ; 
        this.email = email ; 
        this.department  = department ; 
        this.yearsOfExperience  = yearsOfExperience;
        this.courses = new ArrayList<>();
    }

    public void addCourse(Course course ){
        if(course == null )
            throw new IllegalArgumentException("course mustn\'t be null");
        this.courses.add(course);
    }
    public boolean removeCourse(Course course){
        if(course == null )
            throw new IllegalArgumentException("course mustn\'t be null ");
        if(!courses.contains(course))
            return false ; 
        this.courses.remove(course);
        return true ;
    }
    public int getCoursesCount(){
        return this.courses.size();
    }
    public boolean isExperienced(){
        return yearsOfExperience >= 5 ; 
    }
    public void setExperienceYears(int ey){
        if(ey < 0 )
            throw new IllegalArgumentException("years of experience must be greater than zero");
        this.yearsOfExperience = ey ; 
    }

    public boolean isValidEmail(){
        return email.contains("@") && email.endsWith("school.edu");
    }
    


}
