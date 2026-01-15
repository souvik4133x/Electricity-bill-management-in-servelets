package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import service.BillService;
import java.io.IOException;

@WebServlet("/user/pay")
public class PayBillServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
                throws IOException {

                        try {
                                    Long billId = Long.parseLong(req.getParameter("billId"));
                                                new BillService().pay(billId);
                                                            res.sendRedirect("bills");

                                                                    } catch (Exception e) {
                                                                                throw new RuntimeException(e);
                                                                                        }
                                                                                            }
                                                                                            }