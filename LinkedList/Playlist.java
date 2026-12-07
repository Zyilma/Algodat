public abstract class Playlist {
    protected Node head;
    protected Node tail;

    public Playlist() {
        this.head = null;
        this.tail = null;
    }

    // Menambahkan elemen di akhir list (Tail)
    public void tambah(String judul, String detail) {
        Node nodeBaru = new Node(judul, detail);
        if (head == null) {
            head = nodeBaru;
            tail = nodeBaru;
        } else {
            tail.setNext(nodeBaru);
            tail = nodeBaru;
        }
    }

    // Menampilkan seluruh isi playlist
    public void tampilkanDaftar() {
        if (head == null) {
            System.out.println("Playlist masih kosong.");
            return;
        }
        Node current = head;
        int no = 1;
        while (current != null) {
            System.out.println(no + ". " + current.getJudul() + " (" + current.getDetail() + ")");
            current = current.getNext();
            no++;
        }
    }

    // Method abstrak yang diisi oleh child class
    public abstract void putarSpesifik(String judulCari);
}