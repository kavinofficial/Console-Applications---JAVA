abstract  public class User {
    private String userId;
    private String userName;
    private String userBranch;
    private String userBranchIFSCCode;

    public User(String userId, String userName, String userBranch, String userBranchIFSCCode) {
        this.userId = userId;
        this.userName = userName;
        this.userBranch = userBranch;
        this.userBranchIFSCCode = userBranchIFSCCode;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserBranch() {
        return userBranch;
    }

    public void setUserBranch(String userBranch) {
        this.userBranch = userBranch;
    }

    public String getUserBranchIFSCCode() {
        return userBranchIFSCCode;
    }

    public void setUserBranchIFSCCode(String userBranchIFSCCode) {
        this.userBranchIFSCCode = userBranchIFSCCode;
    }

    public String getUserId()
    {
        return userId;
    }
    public abstract void getDetails();
}
