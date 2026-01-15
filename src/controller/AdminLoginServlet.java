package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import service.AdminService;
import model.Admin;
import java.io.IOException;

@WebServlet("/admin/login")
public class AdminLoginServlet extends HttpServlet {

    private AdminService adminService = new AdminService();

        protected void doPost(HttpServletRequest req, HttpServletResponse res)
                    throws ServletException, IOException {

                            String email = req.getParameter("email");
                                    String password = req.getParameter("password");

                                            Admin admin = adminService.login(email, password);

                                                    if (admin == null) {
                                                                req.setAttribute("error", "Invalid admin credentials");
                                                                            req.getRequestDispatcher("/adminLogin.jsp").forward(req, res);
                                                                                    } else {
                                                                                                req.getSession().setAttribute("admin", admin);
                                                                                                            res.sendRedirect("/admin/generateBill.jsp");
                                                                                                                    }
                                                                                                                        }
                                                                                                                        }