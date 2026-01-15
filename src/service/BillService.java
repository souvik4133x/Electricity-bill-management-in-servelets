package service;

import dao.BillDAO;
import model.Bill;
import java.util.List;

public class BillService {

    private BillDAO billDAO = new BillDAO();

        // WB slab calculation
            private double calculateAmount(double units) {

                    if (units <= 10) return units * 8;
                            if (units <= 20) return 80 + (units - 10) * 15;
                                    return 80 + 150 + (units - 20) * 20;
                                        }

                                            // Admin generates bill
                                                public void generate(Long userId, double units) throws Exception {

                                                        Bill bill = new Bill();
                                                                bill.setUserId(userId);
                                                                        bill.setUnits(units);
                                                                                bill.setAmount(calculateAmount(units));

                                                                                        billDAO.save(bill);
                                                                                            }

                                                                                                // User views bills
                                                                                                    public List<Bill> getUserBills(Long userId) throws Exception {
                                                                                                            return billDAO.findByUser(userId);
                                                                                                                }

                                                                                                                    // User pays bill
                                                                                                                        public void pay(Long billId) throws Exception {
                                                                                                                                billDAO.markPaid(billId);
                                                                                                                                    }
                                                                                                                                    }