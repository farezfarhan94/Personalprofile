package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.ProfileBean;

@WebServlet("/ProfileServlet")
public class Profileservlet extends HttpServlet {

    private static final String URL = "jdbc:derby://localhost:1527/student_profiles";
    private static final String USER = "app";
    private static final String PASS = "app";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

                ProfileBean profile = new ProfileBean();
        profile.setName(request.getParameter("name"));
        profile.setStudentId(request.getParameter("studentId"));
        profile.setProgram(request.getParameter("program"));
        profile.setEmail(request.getParameter("email"));
        profile.setIntro(request.getParameter("intro"));

        String[] hobbies = request.getParameterValues("hobbies");
        profile.setHobbies(hobbies == null ? "No hobbies selected" : String.join(", ", hobbies));

                String sql = "INSERT INTO profiles (student_id, name, program, email, hobbies, intro) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");

            try (Connection con = DriverManager.getConnection(URL, USER, PASS);
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, profile.getStudentId());
                ps.setString(2, profile.getName());
                ps.setString(3, profile.getProgram());
                ps.setString(4, profile.getEmail());
                ps.setString(5, profile.getHobbies());
                ps.setString(6, profile.getIntro());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            if ("23505".equals(e.getSQLState())) {   
                request.setAttribute("error", "Student ID ni dah didaftarkan.");
            } else {
                throw new ServletException(e);
            }
        } catch (ClassNotFoundException e) {
            throw new ServletException(e);
        }

                request.setAttribute("profile", profile);
        request.getRequestDispatcher("profile.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.sendRedirect("index.html");
    }
}