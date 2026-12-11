package Library;
public class Library {
    private LibraryItem[] items;
    private Member[] members;
    private int itemCount;
    private int memberCount;
    public Library() {
        items = new LibraryItem[10];
        members = new Member[10];
        itemCount = 0;
        memberCount = 0;
    }
    public LibraryItem findItem(int id) {
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getId() == id) {
                return items[i];
            }
        }
        return null;
    }
    public Member findMember(int id) {
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getId() == id) {
                return members[i];
            }
        }
        return null;
    }
    public boolean addItem(LibraryItem item) {
        if (item == null) {
            System.out.println("Invalid item");
            return false;
        }
        if (itemCount >= 10) {
            System.out.println("Library is full");
            return false;
        }
        if (findItem(item.getId()) != null) {
            System.out.println("Duplicate item ID");
            return false;
        }
        items[itemCount] = item;
        itemCount++;
        System.out.println("Item added successfully");
        return true;
    }
    public boolean registerMember(Member member) {
        if (member == null) {
            System.out.println("Invalid member");
            return false;
        }
        if (memberCount >= 10) {
            System.out.println("Members list is full");
            return false;
        }
        if (findMember(member.getId()) != null) {
            System.out.println("Duplicate member ID");
            return false;
        }
        members[memberCount] = member;
        memberCount++;
        System.out.println("Member registered successfully");
        return true;
    }
    public void displayItems() {
        if (itemCount == 0) {
            System.out.println("No items found");
            return;
        }
        for (int i = 0; i < itemCount; i++) {
            System.out.println(items[i].getSummary());
        }
    }
    public void displayMembers() {
        if (memberCount == 0) {
            System.out.println("No members found");
            return;
        }
        for (int i = 0; i < memberCount; i++) {
            System.out.println(members[i].getSummary());
        }
    }
    public boolean borrowItem(int memberId, int itemId) {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);
        if (member == null || item == null) {
            System.out.println("Member or Item not found");
            return false;
        }
        if (!item.isAvailable()) {
            System.out.println("Item is already borrowed");
            return false;
        }
        if (!member.canBorrow()) {
            System.out.println("Borrowing limit reached");
            return false;
        }
        if (item.borrowBy(memberId)) {
            member.addBorrowed();
            System.out.println("Borrow successful");
            return true;
        }
        return false;
    }
    public double returnItem(int memberId, int itemId, int daysLate) {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);
        if (member == null || item == null) {
            System.out.println("Member or Item not found");
            return -1;
        }
        if (daysLate < 0) {
            System.out.println("Invalid late days");
            return -1;
        }
        if (item.getBorrowerId() != memberId) {
            System.out.println("This member does not hold this item");
            return -1;
        }
        double fee = item.calculateLateFee(daysLate);
        if (item.returnBy(memberId)) {
            member.removeBorrowed();
            return fee;
        }
        return -1;
    }
}