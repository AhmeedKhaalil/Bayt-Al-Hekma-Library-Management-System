package Library;
public class Magazine extends LibraryItem {
    private int issueNumber;
    public Magazine(int id, String title, int issueNumber) {
        super(id, title);
        this.issueNumber = issueNumber;
    }
    @Override
    public String getType() {
        return "Magazine";
    }
    @Override
    public double getDailyFee() {
        return 0.25;
    }
    @Override
    public String getExtraDetail() {
        return "Issue: " + issueNumber;
    }
    public int getIssueNumber() {
        return issueNumber;
    }
}