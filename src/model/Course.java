package model;

public class Course {

    private int id;
    private String title;
    private String duration;

    public Course(int id,String title,String duration){
        this.id=id;
        this.title=title;
        this.duration=duration;
    }

    public int getId(){
        return id;
    }

    public String getTitle(){
        return title;
    }

    public String getDuration(){
        return duration;
    }
}