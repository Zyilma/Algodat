public class Lagu extends Playlist {
    @Override
    public void putarSpesifik(String judulCari) {
        if (head == null) {
            System.out.println("Playlist kosong!");
            return;
        }

        Node current = head;

        while (current != null) {
            if (current.getJudul().equalsIgnoreCase(judulCari)) {
                System.out.println("\n========================================");
                System.out.println("SEDANG DIPUTAR : " + current.getJudul() + " - " + current.getDetail());
                
                // Cek apakah ada lagu berikutnya dalam Linked List
                if (current.getNext() != null) {
                    System.out.println("LAGU BERIKUTNYA    : " + current.getNext().getJudul() + " - " + current.getNext().getDetail());
                } else {
                    System.out.println("LAGU BERIKUTNYA    : (Tidak ada, playlist habis)");
                }
                System.out.println("========================================");
                return;
            }
            current = current.getNext(); // Geser pointer
        }

        System.out.println("Lagu dengan judul '" + judulCari + "' tidak ditemukan dalam playlist.");
    }
}