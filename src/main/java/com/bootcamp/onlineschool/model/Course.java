package com.bootcamp.onlineschool.model;

import java.util.Objects;

public class Course {
    private String courseID ; 
    private String name  ; 
    private int credits ; 

    public Course(String courseID , String name , int credits){
        this.courseID = courseID ; 
        this.name = name ; 
        this.credits = credits ; 
    }

    public String getCourseID(){
        return this.courseID ;
    }
    public String getName(){
        return this.name ; 
    }
    public int getCredits(){
        return this.credits ; 
    }
    public void setName(String name ){
        this.name = name ; 
    }
    public void setCredits(int credits){
        this.credits = credits ;
    }

    @Override 
    public boolean equals(Object o ){
        if(this == o )return true; 
        if(o == null || getClass() != o.getClass())return false ; 
        Course course = (Course) o; 
        return Objects.equals(this.courseID, course.courseID);
    }

    @Override 
    public String toString(){
        return "course id: " + this.courseID + "\t" + 
                "course name: " +this.name + "\t" + 
                "course credits: " + this.credits  + "\t";
    }

    @Override 
    public int hashCode(){
        return Objects.hash(courseID);
    }
}
