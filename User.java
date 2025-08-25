class User {
    private int id;
    private String userName;
    private String emailId;
    private double walletBalance;

    public User(int id, String userName, String emailId, double walletBalance) {
        this.id = id;
        this.userName = userName;
        this.emailId = emailId;
        this.walletBalance = walletBalance;

    }

    public boolean makePayment(double billAmount) {

        if (billAmount <= this.walletBalance) {
            double remainedWalletBalance = this.getWalletBalance() - billAmount;
            this.setWalletBalance(remainedWalletBalance);
            return true;
        } else {
            return false;
        }

    }
    // ! getters started from here...

    public int getId() {
        return this.id;
    }

    public String getUserName() {
        return this.userName;
    }

    public String getEmailId() {
        return this.emailId;
    }

    public double getWalletBalance() {
        return this.walletBalance;
    }

    // ! setters started from here...

    public void setId(int id) {
        this.id = id;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public void setWalletBalance(double walletBalance) {
        this.walletBalance = walletBalance;
    }

}