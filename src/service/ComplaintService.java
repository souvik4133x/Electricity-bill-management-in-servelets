package service;

import dao.ComplaintDAO;
import model.Complaint;
import java.util.List;

public class ComplaintService {

    private ComplaintDAO complaintDAO = new ComplaintDAO();

        // User raises complaint
            public void raise(Complaint complaint) throws Exception {
                    complaintDAO.save(complaint);
                        }

                            // User views own complaints
                                public List<Complaint> userComplaints(Long userId) throws Exception {
                                        return complaintDAO.findByUser(userId);
                                            }

                                                // Admin views all complaints
                                                    public List<Complaint> allComplaints() throws Exception {
                                                            return complaintDAO.findAll();
                                                                }

                                                                    // Admin solves complaint
                                                                        public void solve(Long id) throws Exception {
                                                                                complaintDAO.markSolved(id);
                                                                                    }
                                                                                    }