package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Course;

public class CourseDAO {

    public void addCourse(Course c){

        try{

            Connection con = DBConnection.getConnection();

            String sql="insert into course values(?,?,?)";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1, c.getId());
            ps.setString(2, c.getTitle());
            ps.setString(3, c.getDuration());

            ps.executeUpdate();

            System.out.println("Course Added");

        }catch(Exception e){
            System.out.println(e);
        }
    }

    public void viewCourses(){

        try{

            Connection con=DBConnection.getConnection();

            String sql="select * from course";

            PreparedStatement ps=con.prepareStatement(sql);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){

                System.out.println(
                        rs.getInt("id")+" "+
                        rs.getString("title")+" "+
                        rs.getString("duration")
                );
            }

        }catch(Exception e){
            System.out.println(e);
        }
    }
}