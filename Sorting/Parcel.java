public class Parcel {
    private String receiver;
    private String city;
    private int postalCode;

    public Parcel(String receiver, String city, int postalCode) {
        this.receiver = receiver;
        this.city = city;
        this.postalCode = postalCode;
    }

    public int getPostalCode() { return postalCode; }

    public String toString() {
        return postalCode + " " + city + " - " + receiver;
    }
}
