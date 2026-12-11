package Library;
public abstract class LibraryItem {
    private int id;
    private String title;
    private int borrowerId;
    public LibraryItem(int id, String title) {
        this.id = id;
        this.title = title;
        this.borrowerId = 0;
    }
    public int getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }

    public int getBorrowerId() {
        return borrowerId;
    }
    public abstract String getType();
    public abstract double getDailyFee();
    public abstract String getExtraDetail();
    public boolean isAvailable() {
        return borrowerId == 0;
    }
    public boolean borrowBy(int memberId) {
        if (isAvailable() && memberId > 0) {
            borrowerId = memberId;
            return true;
        }
        return false;
    }
    public boolean returnBy(int memberId) {
        if (borrowerId == memberId && memberId > 0) {
            borrowerId = 0;
            return true;
        }
        return false;
    }
    public double calculateLateFee(int daysLate) {
        return daysLate * getDailyFee();
    }
    public String getSummary() {
        String status;
        if (isAvailable())
            status = "Available";
        else
            status = "Borrowed by: " + borrowerId;
        return getType() + " | ID: " + id +
                " | Title: " + title +
                " | " + getExtraDetail() +
                " | " + status;
    }
}