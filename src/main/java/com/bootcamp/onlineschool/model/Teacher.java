package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.List;

public class Teacher extends User {
    private String department ; 
    private List<Course> coursesTaught ; 

    public Teacher(String teacherId , String name , String email, String department){
        super(teacherId , name , email );
        this.department = department ; 
        this.coursesTaught = new ArrayList<>() ;
    }

    
    /**
     * to give a teacher new course to teach 
     * @param course
    */
   public void assignCourse(Course course){
       this.coursesTaught.add(course);
    }
    /**
     * to remove  a course from the teacher's taught course list
     * @param name
     * @return
    */
   public boolean removeCourse(String name ){
       for (Course course : coursesTaught) {
           if(course.getName().equals(name)){
               coursesTaught.remove(course);
               return true ; 
            }
        }
        return false ;
    }
    public List<Course> getCoursesTaught(){
        return List.copyOf(this.coursesTaught);
    }
    
    public String getDepartment(){
        return this.department ; 
    }
    
    public String getRole(){
        return "Teacher";
    }

    @Override
    public String toString(){
        return "Teacher: " + getName() + "\n"+
                "Email: " + getEmail() + "\n" +
                "Department: " + getDepartment() +"\n";
    }
}
