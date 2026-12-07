package Controller;


import java.io.IOException;

import Model.StaffModel;
import Service.StaffService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class StaffController extends HttpServlet {

    StaffService service = new StaffService();

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        StaffModel staff = new StaffModel();

        staff.setStaffId(
            Integer.parseInt(request.getParameter("staffId"))
        );

        staff.setStaffName(request.getParameter("staffName"));

        staff.setStaffRole(request.getParameter("staffRole"));

        staff.setStaffPassword(request.getParameter("staffPassword"));

        staff.setStaffEmail(request.getParameter("staffEmail"));

        boolean result = service.registerStaff(staff);

        if (result) {

            request.setAttribute("message",
                    "Staff Registration Successful!");

        } else {

            request.setAttribute("message",
                    "Registration Failed! Staff ID may already exist.");
        }

        request.getRequestDispatcher("success.jsp")
               .forward(request, response);
    }
}