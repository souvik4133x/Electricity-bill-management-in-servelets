package dao;

import model.Admin;
import java.sql.*;

public class AdminDAO {

    public Admin findByEmail(String email) {
            try (Connection con = DBUtil.getConnection()) {

                        PreparedStatement ps =
                                        con.prepareStatement("SELECT * FROM admin WHERE email=?");
                                                    ps.setString(1, email);

                                                                ResultSet rs = ps.executeQuery();

                                                                            if (rs.next()) {
                                                                                            Admin a = new Admin();
                                                                                                            a.setEmail(rs.getString("email"));
                                                                                                                            a.setPassword(rs.getString("password"));
                                                                                                                                            return a;
                                                                                                                                                        }
                                                                                                                                                                } catch (Exception e) {
                                                                                                                                                                            throw new RuntimeException(e);
                                                                                                                                                                                    }
                                                                                                                                                                                            return null;
                                                                                                                                                                                                }
                                                                                                                                                                                                }