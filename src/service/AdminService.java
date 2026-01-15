package service;

import dao.AdminDAO;
import model.Admin;

public class AdminService {

    private AdminDAO adminDAO = new AdminDAO();

        public Admin login(String email, String password) {

                if (email == null || password == null) return null;

                        Admin admin = adminDAO.findByEmail(email);

                                if (admin == null) return null;
                                        if (!admin.getPassword().equals(password)) return null;

                                                return admin;
                                                    }
                                                    }