package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import model.Student;

public class StudentDAO {

    public void addStudent(Student s) {

        try {

            Connection con = DBConnection.getConnection();

            String sql="insert into student values(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, s.getId());
            ps.setString(2, s.getName());
            ps.setString(3, s.getEmail());

            ps.executeUpdate();

            System.out.println("Student Added");

        } catch (Exception e) {
            System.out.println(e);
        }

    }

    public void viewStudents() {

        try {

            Connection con = DBConnection.getConnection();

            String sql="select * from student";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                System.out.println(
                        rs.getInt("id")+" "+
                        rs.getString("name")+" "+
                        rs.getString("email")
                );

            }

        } catch (Exception e) {
            System.out.println(e);
        }

    }
}