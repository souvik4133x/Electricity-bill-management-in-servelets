package dao;

import model.Bill;
import java.sql.*;
import java.util.*;

public class BillDAO {

    public void save(Bill bill) throws Exception {
            Connection con = DBUtil.getConnection();
                    PreparedStatement ps = con.prepareStatement(
                                "INSERT INTO bill(user_id,units,amount,status) VALUES(?,?,?,?)"
                                        );
                                                ps.setLong(1, bill.getUserId());
                                                        ps.setDouble(2, bill.getUnits());
                                                                ps.setDouble(3, bill.getAmount());
                                                                        ps.setString(4, "UNPAID");
                                                                                ps.executeUpdate();
                                                                                    }

                                                                                        public List<Bill> findByUser(Long userId) throws Exception {
                                                                                                List<Bill> list = new ArrayList<>();
                                                                                                        Connection con = DBUtil.getConnection();
                                                                                                                PreparedStatement ps =
                                                                                                                            con.prepareStatement("SELECT * FROM bill WHERE user_id=?");
                                                                                                                                    ps.setLong(1, userId);

                                                                                                                                            ResultSet rs = ps.executeQuery();

                                                                                                                                                    while (rs.next()) {
                                                                                                                                                                Bill b = new Bill();
                                                                                                                                                                            b.setId(rs.getLong("id"));
                                                                                                                                                                                        b.setUserId(rs.getLong("user_id"));
                                                                                                                                                                                                    b.setAmount(rs.getDouble("amount"));
                                                                                                                                                                                                                b.setStatus(rs.getString("status"));
                                                                                                                                                                                                                            list.add(b);
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                            return list;
                                                                                                                                                                                                                                                }

                                                                                                                                                                                                                                                    public void markPaid(Long billId) throws Exception {
                                                                                                                                                                                                                                                            Connection con = DBUtil.getConnection();
                                                                                                                                                                                                                                                                    PreparedStatement ps =
                                                                                                                                                                                                                                                                                con.prepareStatement("UPDATE bill SET status='PAID' WHERE id=?");
                                                                                                                                                                                                                                                                                        ps.setLong(1, billId);
                                                                                                                                                                                                                                                                                                ps.executeUpdate();
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                    }