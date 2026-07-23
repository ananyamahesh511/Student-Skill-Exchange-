package dao;

import java.sql.*;
import Model.User;
import util.DBConnection;

public class UserDAO {

    public boolean registerUser(User user) {

        boolean status = false;

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO users(name, usn, email, username, password, role) VALUES(?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, user.getName());
            ps.setString(2, user.getUsn());
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getUsername());
            ps.setString(5, user.getPassword());
            ps.setString(6, "student");

            int rows = ps.executeUpdate();

            if (rows > 0)
                status = true;

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    public User login(String username, String password) {

        User user = null;

        try {
            Connection con = DBConnection.getConnection();

            String sql =
                    "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                user = new User();

                user.setUserId(rs.getInt("user_id"));
                user.setName(rs.getString("name"));
                user.setUsername(rs.getString("username"));
                user.setRole(rs.getString("role"));

                updateOnlineStatus(
                        rs.getInt("user_id"), true);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return user;
    }

    public void updateOnlineStatus(
            int userId,
            boolean status) {

        try {
            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "UPDATE users SET is_online=? WHERE user_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setBoolean(1, status);
            ps.setInt(2, userId);

            ps.executeUpdate();

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}