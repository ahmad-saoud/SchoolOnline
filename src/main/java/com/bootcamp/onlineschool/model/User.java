package com.bootcamp.onlineschool.model;

import java.util.Objects;

public abstract class User {
    protected String id ; 
    protected String name ; 
    protected String email ;

    public User(String id , String name , String email ){
        this.id = id  ;
        this.name = name ; 
        this.email = email ; 
    }

    public abstract String getRole();
    public String getID(){
        return this.id ; 
    }
    public String getName(){
        return this.name ;
    }
    public String getEmail(){
        return this.email ; 
    }
    public void setID(String ID){
        this.id = ID ; 
    }
    public void setName(String name ){
        this.name = name ; 
    }
    public void setEmail(String email){
        this.email = email ; 
    }

    @Override 
    public String toString(){
        return  "id: " + this.id + "\t" +
                "name: " + this.name + "\t" +
                "email: " + this.email +"\t" ; 
    }
    @Override 
    public int hashCode(){
        return Objects.hash(this.id);
    }
    @Override 
    public boolean equals(Object o ){
        if(o == null )return false ; 
        if(o == this ) return true ; 
        return Objects.equals((User)o , this) ; 
    }

}
