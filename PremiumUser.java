class PremiumUser extends User {

    int rewardPoints;

    public PremiumUser(int id, String userName, String emailId, double walletBalance) {
        super(id, userName, emailId, walletBalance);
    }

    @Override
    public boolean makePayment(double billAmount) {
        if (billAmount <= this.getWalletBalance()) {
            double remainedWalletBalance = this.getWalletBalance() - billAmount;
            this.setWalletBalance(remainedWalletBalance);
            int discountRewards = (int) ((int) billAmount / 100.0 * 10);
            int rePoints = this.getRewardPoints() + discountRewards;
            this.setRewardPoints(rePoints);
            return true;
        } else {
            return false;
        }

}

    public int getRewardPoints() {
        return this.rewardPoints;
    }

    public void setRewardPoints(int rewardPoints) {
        this.rewardPoints = rewardPoints;
    }

}
