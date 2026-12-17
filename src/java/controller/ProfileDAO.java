package controller;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

/**
 * ProfileDAO - all SQL for the profiles table in one place.
 */
public class ProfileDAO {

    /**
     * Inserts a new profile and returns the generated id.
     * Uses an Oracle PL/SQL block with RETURNING because
     * getGeneratedKeys() on Oracle returns the ROWID, not the id.
     */
    public int insert(ProfileBean p) throws SQLException {
        String sql = "BEGIN INSERT INTO profiles (name, student_id, program, email, hobbies, intro) "
                   + "VALUES (?, ?, ?, ?, ?, ?) RETURNING id INTO ?; END;";
        try (Connection c = DBConnection.getConnection();
             CallableStatement cs = c.prepareCall(sql)) {
            cs.setString(1, p.getName());
            cs.setString(2, p.getStudentId());
            cs.setString(3, p.getProgram());
            cs.setString(4, p.getEmail());
            cs.setString(5, p.getHobbies());
            cs.setString(6, p.getIntro());
            cs.registerOutParameter(7, Types.INTEGER);
            cs.execute();
            return cs.getInt(7);
        }
    }

    /** All profiles, newest first. */
    public List<ProfileBean> findAll() throws SQLException {
        return query("SELECT * FROM profiles ORDER BY id DESC");
    }

    public ProfileBean findById(int id) throws SQLException {
        String sql = "SELECT * FROM profiles WHERE id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    /**
     * Unique feature: search by name or student ID, plus optional filters
     * by program and hobby. Any argument may be empty to skip it.
     */
    public List<ProfileBean> search(String keyword, String program, String hobby) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT * FROM profiles WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append(" AND (LOWER(name) LIKE ? OR LOWER(student_id) LIKE ?)");
            String like = "%" + keyword.trim().toLowerCase() + "%";
            params.add(like);
            params.add(like);
        }
        if (program != null && !program.trim().isEmpty()) {
            sql.append(" AND LOWER(program) LIKE ?");
            params.add("%" + program.trim().toLowerCase() + "%");
        }
        if (hobby != null && !hobby.trim().isEmpty()) {
            sql.append(" AND LOWER(hobbies) LIKE ?");
            params.add("%" + hobby.trim().toLowerCase() + "%");
        }
        sql.append(" ORDER BY id DESC");

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                List<ProfileBean> list = new ArrayList<>();
                while (rs.next()) {
                    list.add(map(rs));
                }
                return list;
            }
        }
    }

    public boolean update(ProfileBean p) throws SQLException {
        String sql = "UPDATE profiles SET name=?, student_id=?, program=?, email=?, hobbies=?, intro=? WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getStudentId());
            ps.setString(3, p.getProgram());
            ps.setString(4, p.getEmail());
            ps.setString(5, p.getHobbies());
            ps.setString(6, p.getIntro());
            ps.setInt(7, p.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM profiles WHERE id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private List<ProfileBean> query(String sql) throws SQLException {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<ProfileBean> list = new ArrayList<>();
            while (rs.next()) {
                list.add(map(rs));
            }
            return list;
        }
    }

    private ProfileBean map(ResultSet rs) throws SQLException {
        ProfileBean p = new ProfileBean();
        p.setId(rs.getInt("id"));
        p.setName(rs.getString("name"));
        p.setStudentId(rs.getString("student_id"));
        p.setProgram(rs.getString("program"));
        p.setEmail(rs.getString("email"));
        p.setHobbies(rs.getString("hobbies"));
        p.setIntro(rs.getString("intro"));
        return p;
    }
}
