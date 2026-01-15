package model;

public class Bill {

    private Long id;
        private Long userId;
            private double units;
                private double amount;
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

                                                                                        public double getUnits() {
                                                                                                return units;
                                                                                                    }

                                                                                                        public void setUnits(double units) {
                                                                                                                this.units = units;
                                                                                                                    }

                                                                                                                        public double getAmount() {
                                                                                                                                return amount;
                                                                                                                                    }

                                                                                                                                        public void setAmount(double amount) {
                                                                                                                                                this.amount = amount;
                                                                                                                                                    }

                                                                                                                                                        public String getStatus() {
                                                                                                                                                                return status;
                                                                                                                                                                    }

                                                                                                                                                                        public void setStatus(String status) {
                                                                                                                                                                                this.status = status;
                                                                                                                                                                                    }
                                                                                                                                                                                    }