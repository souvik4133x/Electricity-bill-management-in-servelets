package model;

public class Complaint {

    private Long id;
        private Long userId;
            private String subject;
                private String description;
                    private String status;

                        public Long getId() {
                                return id;
                                    }

                                        public void setId(Long id) {
                                                this.id = id;
                                                    }

                                                        public Long getUserId() {
                                                                return userId;
                                                                    }

                                                                        public void setUserId(Long userId) {
                                                                                this.userId = userId;
                                                                                    }

                                                                                        public String getSubject() {
                                                                                                return subject;
                                                                                                    }

                                                                                                        public void setSubject(String subject) {
                                                                                                                this.subject = subject;
                                                                                                                    }

                                                                                                                        public String getDescription() {
                                                                                                                                return description;
                                                                                                                                    }

                                                                                                                                        public void setDescription(String description) {
                                                                                                                                                this.description = description;
                                                                                                                                                    }

                                                                                                                                                        public String getStatus() {
                                                                                                                                                                return status;
                                                                                                                                                                    }

                                                                                                                                                                        public void setStatus(String status) {
                                                                                                                                                                                this.status = status;
                                                                                                                                                                                    }
                                                                                                                                                                                    }