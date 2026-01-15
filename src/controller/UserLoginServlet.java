package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import service.UserService;
import model.User;
import java.io.IOException;

@WebServlet("/login")
public class UserLoginServlet extends HttpServlet {

    private UserService userService = new UserService();

        protected void doPost(HttpServletRequest req, HttpServletResponse res)
                    throws ServletException, IOException {

                            String email = req.getParameter("email");
                                    String password = req.getParameter("password");

                                            User user = userService.login(email, password);

                                                    if (user == null) {
                                                                req.setAttribute("error", "Invalid credentials");
                                                                            req.getRequestDispatcher("login.jsp").forward(req, res);
                                                                                    } else {
                                                                                                req.getSession().setAttribute("user", user);
                                                                                                            res.sendRedirect("dashboard.jsp");
                                                                                                                    }
                                                                                                                        }
                                                                                                                        }