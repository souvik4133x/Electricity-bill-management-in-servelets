package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import service.ComplaintService;
import model.*;
import java.io.IOException;

@WebServlet("/user/complaint")
public class UserComplaintServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
                throws IOException {

                        try {
                                    User user = (User) req.getSession().getAttribute("user");

                                                Complaint c = new Complaint();
                                                            c.setUserId(user.getId());
                                                                        c.setSubject(req.getParameter("subject"));
                                                                                    c.setDescription(req.getParameter("description"));

                                                                                                new ComplaintService().raise(c);
                                                                                                            res.sendRedirect("complaints");

                                                                                                                    } catch (Exception e) {
                                                                                                                                throw new RuntimeException(e);
                                                                                                                                        }
                                                                                                                                            }
                                                                                                                                            }