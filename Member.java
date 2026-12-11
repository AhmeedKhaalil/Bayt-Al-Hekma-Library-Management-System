package Library;
public class Member {
    private int id;
    private String name;
    private int borrowedCount;
    private int borrowingLimit;
    public Member(int id, String name, int borrowingLimit) {
        this.id = id;
        this.name = name;
        this.borrowingLimit = borrowingLimit;
        this.borrowedCount = 0;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getBorrowedCount() {
        return borrowedCount;
    }
    public int getBorrowingLimit() {
        return borrowingLimit;
    }
    public String getType() {
        return "Member";
    }
    public String getExtraDetail() {
        return "";
    }
    public boolean canBorrow() {
        return borrowedCount < borrowingLimit;
    }
    public void addBorrowed() {
        borrowedCount++;
    }
    public void removeBorrowed() {
        if (borrowedCount > 0) {
            borrowedCount--;
        }
    }
    public String getSummary() {
        return getType() + " | ID: " + id +
                " | Name: " + name +
                " | " + getExtraDetail() +
                " | Borrowed: " + borrowedCount +
                "/" + borrowingLimit;
    }
}