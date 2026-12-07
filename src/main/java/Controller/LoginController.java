package Controller;



import java.io.IOException;

import Service.StaffService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginController extends HttpServlet {

    StaffService service = new StaffService();

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int staffId = Integer.parseInt(
            request.getParameter("staffId")
        );

        String password =
            request.getParameter("staffPassword");

        boolean result = service.loginStaff(staffId, password);

        if (result) {

            request.getSession().setAttribute("staffId", staffId);

            response.sendRedirect("dashboard.jsp");

        } else {

            request.setAttribute("message",
                "Invalid Username or Password");

            request.getRequestDispatcher("login.jsp")
                   .forward(request, response);
        }
    }
}