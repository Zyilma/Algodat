public class Node {
    private String judul;
    private String detail;
    private Node next;

    public Node(String judul, String detail) {
        this.judul = judul;
        this.detail = detail;
        this.next = null;
    }

    public String getJudul() { return judul; }
    public String getDetail() { return detail; }
    public Node getNext() { return next; }
    public void setNext(Node next) { this.next = next; }
}