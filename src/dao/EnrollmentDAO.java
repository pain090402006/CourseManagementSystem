package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Enrollment;

public class EnrollmentDAO {

    public void enrollStudent(Enrollment e){

        try{

            Connection con=DBConnection.getConnection();

            String sql="insert into enrollment(student_id,course_id) values(?,?)";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1, e.getStudentId());
            ps.setInt(2, e.getCourseId());

            ps.executeUpdate();

            System.out.println("Enrollment Successful");

        }catch(Exception ex){
            System.out.println(ex);
        }
    }

    public void viewEnrollments(){

        try{

            Connection con = DBConnection.getConnection();

            String sql =
            "SELECT e.id, s.name, e.course_id " +
            "FROM enrollment e " +
            "JOIN student s ON e.student_id = s.id";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                System.out.println(
                        rs.getInt("id") + " " +
                        rs.getString("name") + " " +
                        rs.getString("course_id")
                );

            }

        }catch(Exception e){
            System.out.println(e);
        }
    }
}