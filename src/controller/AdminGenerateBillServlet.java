package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import service.BillService;
import java.io.IOException;

@WebServlet("/admin/generateBill")
public class AdminGenerateBillServlet extends HttpServlet {

    private BillService billService = new BillService();

        protected void doPost(HttpServletRequest req, HttpServletResponse res)
                    throws IOException {

                            try {
                                        Long userId = Long.parseLong(req.getParameter("userId"));
                                                    double units = Double.parseDouble(req.getParameter("units"));

                                                                billService.generate(userId, units);
                                                                            res.sendRedirect("/admin/generateBill.jsp");

                                                                                    } catch (Exception e) {
                                                                                                throw new RuntimeException(e);
                                                                                                        }
                                                                                                            }
                                                                                                            }