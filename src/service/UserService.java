package service;

import dao.UserDAO;
import model.User;

public class UserService {

    private UserDAO userDAO = new UserDAO();

        public User login(String email, String password) {

                if (email == null || password == null) return null;

                        User user = userDAO.findByEmail(email);

                                if (user == null) return null;
                                        if (!user.getPassword().equals(password)) return null;

                                                return user;
                                                    }
                                                    }