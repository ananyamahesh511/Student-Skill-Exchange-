package dao;

import java.sql.*;
import util.DBConnection;

public class DashboardDAO {

    public int getOnlineUsers() {

        int count = 0;

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT COUNT(*) FROM users WHERE is_online=true";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next())
                count = rs.getInt(1);

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }

    public int getPendingRequests(
            int userId) {

        int count = 0;

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT COUNT(*) FROM requests WHERE mentor_id=? AND status='requested'";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next())
                count = rs.getInt(1);

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }
}