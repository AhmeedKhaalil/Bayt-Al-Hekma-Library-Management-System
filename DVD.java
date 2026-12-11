package Library;
public class DVD extends LibraryItem {
    private int duration;
    public DVD(int id, String title, int duration) {
        super(id, title);
        this.duration = duration;
    }
    @Override
    public String getType() {
        return "DVD";
    }
    @Override
    public double getDailyFee() {
        return 1.00;
    }
    @Override
    public String getExtraDetail() {
        return "Duration: " + duration + " minutes";
    }
    public int getDuration() {
        return duration;
    }
}