public class SortingDemo {
    public static void main(String[] args) {

        Book[] returned = {
            new Book("Algoritma dan Pemrograman", "005"),
            new Book("Kalkulus", "510"),
            new Book("Basis Data", "005"),
            new Book("Fisika Dasar", "530"),
            new Book("Sejarah Indonesia", "959"),
            new Book("Kimia Organik", "540"),
            new Book("Laskar Pelangi", "899"),
            new Book("Ensiklopedia Umum", "030")
        };
        int lastBook = returned.length - 1;
        BookSorter bookSorter = new BookSorter();
        System.out.println("=== Merge Sort: library books ===");
        System.out.println("start : "
                + bookSorter.callNumbers(returned, 0, lastBook));
        bookSorter.mergeSort(returned, 0, lastBook);
        printAll(returned);

        Parcel[] parcels = {
            new Parcel("Sari", "Surabaya", 60111),
            new Parcel("Budi", "Mataram", 83111),
            new Parcel("Dewi", "Jakarta", 10110),
            new Parcel("Andi", "Makassar", 90111),
            new Parcel("Rina", "Mataram", 83111),
            new Parcel("Joko", "Bandung", 40111),
            new Parcel("Tono", "Denpasar", 80111),
            new Parcel("Lina", "Medan", 20111)
        };
        int lastParcel = parcels.length - 1;
        ParcelSorter parcelSorter = new ParcelSorter();
        System.out.println();
        System.out.println("=== Quick Sort: expedition parcels ===");
        System.out.println("start : "
                + parcelSorter.postalCodes(parcels, 0, lastParcel));
        parcelSorter.quickSort(parcels, 0, lastParcel);
        printAll(parcels);
    }

    static void printAll(Object[] items) {
        for (int i = 0; i < items.length; i++) {
            System.out.println((i + 1) + ". " + items[i]);
        }
    }
}
