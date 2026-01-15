package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import service.BillService;
import model.User;
import java.io.IOException;

@WebServlet("/user/bills")
public class UserBillsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
                throws ServletException, IOException {

                        try {
                                    User user = (User) req.getSession().getAttribute("user");

                                                req.setAttribute(
                                                                "bills",
                                                                                new BillService().getUserBills(user.getId())
                                                                                            );

                                                                                                        req.getRequestDispatcher("bills.jsp").forward(req, res);

                                                                                                                } catch (Exception e) {
                                                                                                                            throw new RuntimeException(e);
                                                                                                                                    }
                                                                                                                                        }
                                                                                                                                        }