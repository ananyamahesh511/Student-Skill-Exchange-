package dao;

import java.sql.*;
import util.DBConnection;

public class RequestDAO {

    public boolean sendRequest(
            int learnerId,
            int mentorId,
            int skillId) {

        boolean status = false;

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                "INSERT INTO requests(learner_id, mentor_id, skill_id) VALUES(?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, learnerId);
            ps.setInt(2, mentorId);
            ps.setInt(3, skillId);

            int rows = ps.executeUpdate();

            if (rows > 0)
                status = true;

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    public boolean updateStatus(
            int requestId,
            String status) {

        boolean result = false;

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "UPDATE requests SET status=? WHERE request_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, requestId);

            int rows = ps.executeUpdate();

            if (rows > 0)
                result = true;

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }
    public ResultSet getRequestsByLearner(int learnerId)
            throws Exception {

        Connection con = DBConnection.getConnection();

        String sql =
            "SELECT r.request_id, u.name, s.skill_name, r.status " +
            "FROM requests r " +
            "JOIN users u ON r.mentor_id = u.user_id " +
            "JOIN skills s ON r.skill_id = s.skill_id " +
            "WHERE r.learner_id = ?";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setInt(1, learnerId);

        return ps.executeQuery();
    }
    public ResultSet getRequestsForMentor(int mentorId)
            throws Exception {

        Connection con = DBConnection.getConnection();

        String sql =
            "SELECT r.request_id, u.name, s.skill_name, r.status " +
            "FROM requests r " +
            "JOIN users u ON r.learner_id = u.user_id " +
            "JOIN skills s ON r.skill_id = s.skill_id " +
            "WHERE r.mentor_id = ?";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setInt(1, mentorId);

        return ps.executeQuery();
    }
}