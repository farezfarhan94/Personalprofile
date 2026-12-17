package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.ProfileBean;

@WebServlet("/ViewProfilesServlet")
public class ViewProfilesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<ProfileBean> profiles = new ArrayList<>();

        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");

                                    String keyword = request.getParameter("keyword");
            if (keyword == null) {
                keyword = "";
            }
            String like = "%" + keyword.trim().toLowerCase() + "%";

            String sql = "SELECT * FROM profiles "
                       + "WHERE LOWER(name) LIKE ? OR LOWER(student_id) LIKE ? "
                       + "ORDER BY name";

            try (Connection con = DriverManager.getConnection(
                        "jdbc:derby://localhost:1527/student_profiles", "app", "app");
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, like);
                ps.setString(2, like);

                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        ProfileBean p = new ProfileBean();
                        p.setStudentId(rs.getString("student_id"));
                        p.setName(rs.getString("name"));
                        p.setProgram(rs.getString("program"));
                        p.setEmail(rs.getString("email"));
                        p.setHobbies(rs.getString("hobbies"));
                        p.setIntro(rs.getString("intro"));
                        profiles.add(p);
                    }
                }
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }

        request.setAttribute("profiles", profiles);
        request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
    }
}