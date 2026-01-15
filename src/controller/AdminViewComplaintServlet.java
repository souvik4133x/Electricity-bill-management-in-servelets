package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import service.ComplaintService;
import java.io.IOException;

@WebServlet("/admin/complaints")
public class AdminViewComplaintServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
                throws ServletException, IOException {

                        try {
                                    req.setAttribute(
                                                    "complaints",
                                                                    new ComplaintService().allComplaints()
                                                                                );

                                                                                            req.getRequestDispatcher("complaints.jsp").forward(req, res);

                                                                                                    } catch (Exception e) {
                                                                                                                throw new RuntimeException(e);
                                                                                                                        }
                                                                                                                            }
                                                                                                                            }