package messageApp.MessageAppDemo.Dto;

public enum FriendrequestStatus {
    
    PENDING("Pending"),
    ACCEPTED("Accepted"),
    REJECTED("Rejected");

    private final String status;
    FriendrequestStatus(String status) {
        this.status = status;
    }
    public String getStatus() {
        return status;
    }
}
