package dao;

import model.User;
import java.sql.*;

public class UserDAO {

    public User findByEmail(String email) {
            try (Connection con = DBUtil.getConnection()) {

                        PreparedStatement ps =
                                        con.prepareStatement("SELECT * FROM users WHERE email=?");
                                                    ps.setString(1, email);

                                                                ResultSet rs = ps.executeQuery();

                                                                            if (rs.next()) {
                                                                                            User u = new User();
                                                                                                            u.setId(rs.getLong("id"));
                                                                                                                            u.setEmail(rs.getString("email"));
                                                                                                                                            u.setPassword(rs.getString("password"));
                                                                                                                                                            return u;
                                                                                                                                                                        }
                                                                                                                                                                                } catch (Exception e) {
                                                                                                                                                                                            throw new RuntimeException(e);
                                                                                                                                                                                                    }
                                                                                                                                                                                                            return null;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                }