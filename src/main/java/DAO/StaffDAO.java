



package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import Model.StaffModel;
import Util.DBConnection;

public class StaffDAO {

    // Staff Registration
    public boolean registerStaff(StaffModel staff) {

        String sql = "INSERT INTO staff VALUES (?, ?, ?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, staff.getStaffId());
            ps.setString(2, staff.getStaffName());
            ps.setString(3, staff.getStaffRole());
            ps.setString(4, staff.getStaffPassword());
            ps.setString(5, staff.getStaffEmail());

            int result = ps.executeUpdate();

            ps.close();
            con.close();

            return result > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Staff Login
    public boolean loginStaff(int staffId, String password) {

        String sql = "SELECT * FROM staff WHERE staff_id = ? AND staff_password = ?";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, staffId);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            boolean status = rs.next();

            rs.close();
            ps.close();
            con.close();

            return status;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}