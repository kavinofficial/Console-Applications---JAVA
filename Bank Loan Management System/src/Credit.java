public class Credit {
    private String creditId;
    private double creditScore;
    public Credit(String creditId , double creditScore)
    {
        this.creditId = creditId;
        this.creditScore = creditScore;
    }

    public String getCreditId() {
        return creditId;
    }

    public void setCreditId(String creditId) {
        this.creditId = creditId;
    }

    public double getCreditScore() {
        return creditScore;
    }

    public void setCreditScore(double creditScore) {
        this.creditScore = creditScore;
    }
}
