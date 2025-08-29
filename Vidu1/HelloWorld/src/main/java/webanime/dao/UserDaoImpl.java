package webanime.dao;

import java.sql.*;
import webanime.models.User;
import webanime.controllers.DBConnection;


public class UserDaoImpl implements UserDao {
    private Connection conn;
    private PreparedStatement ps;
    private ResultSet rs;

    @Override
    public User get(String username) {
        String sql = "SELECT * FROM [User] WHERE username = ?";
        try {
            conn = new DBConnection().getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            rs = ps.executeQuery();
            if (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setEmail(rs.getString("email"));
                u.setUserName(rs.getString("username"));
                u.setFullName(rs.getString("fullname"));
                u.setPassWord(rs.getString("password"));
                u.setAvatar(rs.getString("avatar"));
                u.setRoleid(rs.getInt("roleid"));
                u.setPhone(rs.getString("phone"));
                u.setCreatedDate(rs.getDate("createdDate"));
                return u;
            }
        } catch (Exception e) {
            e.printStackTrace(); // có thể log
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception ignored) {}
            try { if (ps != null) ps.close(); } catch (Exception ignored) {}
            try { if (conn != null) conn.close(); } catch (Exception ignored) {}
        }
        return null;
    }
    @Override
    public void insert(User user) {
        String sql = "INSERT INTO [User](email, username, fullname, [password], avatar, roleid, phone, createdDate) "
                   + "VALUES (?,?,?,?,?,?,?,?)";
        try (Connection conn = new DBConnection().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getEmail());
            ps.setString(2, user.getUserName());
            ps.setString(3, user.getFullName());
            ps.setString(4, user.getPassWord());
            ps.setString(5, user.getAvatar());
            ps.setInt(6,  user.getRoleid());
            ps.setString(7, user.getPhone());
            ps.setDate(8, user.getCreatedDate());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }


    @Override
    public boolean checkExistEmail(String email) {
        String q = "SELECT 1 FROM [User] WHERE email = ?";
        try (Connection conn = new DBConnection().getConnection();
             PreparedStatement ps = conn.prepareStatement(q)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    @Override
    public boolean checkExistUsername(String username) {
        String q = "SELECT 1 FROM [User] WHERE username = ?";
        try (Connection conn = new DBConnection().getConnection();
             PreparedStatement ps = conn.prepareStatement(q)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    @Override
    public boolean checkExistPhone(String phone) {
        String q = "SELECT 1 FROM [User] WHERE phone = ?";
        try (Connection conn = new DBConnection().getConnection();
             PreparedStatement ps = conn.prepareStatement(q)) {
            ps.setString(1, phone);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }
    @Override
    public boolean existsByEmailOrUsername(String emailOrUsername) {
        String q = "SELECT 1 FROM [User] WHERE email = ? OR username = ?";
        try (Connection c = new DBConnection().getConnection();
             PreparedStatement ps = c.prepareStatement(q)) {
            ps.setString(1, emailOrUsername);
            ps.setString(2, emailOrUsername);
            try (ResultSet rs = ps.executeQuery()) { return rs.next(); }
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    @Override
    public String findUsernameByEmailOrUsername(String emailOrUsername) {
        String q = "SELECT TOP 1 username FROM [User] WHERE email = ? OR username = ?";
        try (Connection c = new DBConnection().getConnection();
             PreparedStatement ps = c.prepareStatement(q)) {
            ps.setString(1, emailOrUsername);
            ps.setString(2, emailOrUsername);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getString(1);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public void saveResetToken(String username, String token, Timestamp expiresAt) {
        String sql = "INSERT INTO PasswordReset(username, token, expiresAt) VALUES (?,?,?)";
        try (Connection c = new DBConnection().getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, token);
            ps.setTimestamp(3, expiresAt);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @Override
    public String findUsernameByToken(String token) {
        String q = "SELECT username FROM PasswordReset WHERE token = ? AND expiresAt > GETDATE()";
        try (Connection c = new DBConnection().getConnection();
             PreparedStatement ps = c.prepareStatement(q)) {
            ps.setString(1, token);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getString(1);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public void deleteToken(String token) {
        try (Connection c = new DBConnection().getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM PasswordReset WHERE token=?")) {
            ps.setString(1, token);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @Override
    public void updatePassword(String username, String newPlainPassword) {
        String sql = "UPDATE [User] SET [password] = ? WHERE username = ?";
        try (Connection c = new DBConnection().getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, newPlainPassword);
            ps.setString(2, username);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
}
