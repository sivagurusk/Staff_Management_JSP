package Service;



import DAO.StaffDAO;
import Model.StaffModel;

public class StaffService {

    StaffDAO dao = new StaffDAO();

    // Registration
    public boolean registerStaff(StaffModel staff) {

        if (staff.getStaffName() == null ||
            staff.getStaffName().trim().isEmpty()) {

            return false;
        }

        if (staff.getStaffEmail() == null ||
            staff.getStaffEmail().trim().isEmpty()) {

            return false;
        }

        return dao.registerStaff(staff);
    }

    // Login
    public boolean loginStaff(int staffId, String password) {

        return dao.loginStaff(staffId, password);
    }
}