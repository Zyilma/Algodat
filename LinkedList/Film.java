public class Film extends Playlist {

    @Override
    public void putarSpesifik(String judulCari) {
        if (head == null) {
            System.out.println("Playlist kosong!");
            return;
        }

        Node current = head;

        // Mencari node yang judulnya cocok (Case-Insensitive)
        while (current != null) {
            if (current.getJudul().equalsIgnoreCase(judulCari)) {
                System.out.println("\n========================================");
                System.out.println("SEDANG DIPUTAR : " + current.getJudul() + " - " + current.getDetail());
                
                // Cek apakah ada lagu berikutnya dalam Linked List
                if (current.getNext() != null) {
                    System.out.println("FILM BERIKUTNYA    : " + current.getNext().getJudul() + " - " + current.getNext().getDetail());
                } else {
                    System.out.println("FILM BERIKUTNYA     : (Tidak ada, playlist habis)");
                }
                System.out.println("========================================");
                return;
            }
            current = current.getNext(); // Geser pointer
        }

        System.out.println("Film dengan judul '" + judulCari + "' tidak ditemukan dalam playlist.");
    }
}