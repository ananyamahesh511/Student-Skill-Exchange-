package dao;

import java.sql.*;
import java.util.*;

import Model.Skill;
import util.DBConnection;

public class SkillDAO {

    // Add a skill for a user
    public boolean addSkill(int userId, int skillId, String type) {

        boolean status = false;

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO user_skills(user_id, skill_id, type) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setInt(2, skillId);
            ps.setString(3, type);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // Number of skills user teaches
    public int getTeachingCount(int userId) {
        return getSkillCount(userId, "teach");
    }

    // Number of skills user learns
    public int getLearningCount(int userId) {
        return getSkillCount(userId, "learn");
    }

    // Common method to count skills
    private int getSkillCount(int userId, String type) {

        int count = 0;

        try {
            Connection con = DBConnection.getConnection();

            String sql =
                    "SELECT COUNT(*) FROM user_skills WHERE user_id=? AND type=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setString(2, type);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                count = rs.getInt(1);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }

    // Get all skills from database
    public List<Skill> getAllSkills() {

        List<Skill> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM skills";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Skill skill = new Skill();

                skill.setSkillId(rs.getInt("skill_id"));
                skill.setSkillName(rs.getString("skill_name"));

                list.add(skill);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Find mentors who teach a specific skill
    public ResultSet findMentors(int skillId, Connection con)
            throws SQLException {

        String sql =
                "SELECT u.user_id, u.name " +
                "FROM users u " +
                "JOIN user_skills us " +
                "ON u.user_id = us.user_id " +
                "WHERE us.skill_id=? " +
                "AND us.type='teach'";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, skillId);

        return ps.executeQuery();
    }
}