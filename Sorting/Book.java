public class Book {
    private String title;
    private String callNumber;

    public Book(String title, String callNumber) {
        this.title = title;
        this.callNumber = callNumber;
    }

    public String getCallNumber() { return callNumber; }

    public String toString() {
        return callNumber + " - " + title;
    }
}
