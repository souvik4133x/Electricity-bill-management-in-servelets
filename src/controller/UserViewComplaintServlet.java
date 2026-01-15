package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import service.ComplaintService;
import model.User;
import java.io.IOException;

@WebServlet("/user/complaints")
public class UserViewComplaintServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
                throws ServletException, IOException {

                        try {
                                    User user = (User) req.getSession().getAttribute("user");

                                                req.setAttribute(
                                                                "complaints",
                                                                                new ComplaintService().userComplaints(user.getId())
                                                                                            );

                                                                                                        req.getRequestDispatcher("complaints.jsp").forward(req, res);

                                                                                                                } catch (Exception e) {
                                                                                                                            throw new RuntimeException(e);
                                                                                                                                    }
                                                                                                                                        }
                                                                                                                                        }