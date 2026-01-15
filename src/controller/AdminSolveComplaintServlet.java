package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import service.ComplaintService;
import java.io.IOException;

@WebServlet("/admin/solve")
public class AdminSolveComplaintServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
                throws IOException {

                        try {
                                    Long id = Long.parseLong(req.getParameter("id"));
                                                new ComplaintService().solve(id);
                                                            res.sendRedirect("complaints");

                                                                    } catch (Exception e) {
                                                                                throw new RuntimeException(e);
                                                                                        }
                                                                                            }
                                                                                            }