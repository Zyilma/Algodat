import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // --- Menu Pertama ---
        System.out.println("=== PILIH APLIKASI PEMUTAR ===");
        System.out.println("1. Pemutar Lagu");
        System.out.println("2. Pemutar Film");
        System.out.print("Pilih menu (1/2): ");
        int pilihan = input.nextInt();
        input.nextLine(); 

        if (pilihan == 1) {
            Playlist playlistLagu = new Lagu();

            playlistLagu.tambah("Komang", "Raim Laode");
            playlistLagu.tambah("Levitating", "Dua Lipa");
            playlistLagu.tambah("Bernaung", "Feby Putri");

            System.out.println("\n=== DAFTAR PLAYLIST LAGU ===");
            playlistLagu.tampilkanDaftar();

            System.out.print("\nMasukkan judul lagu yang ingin diputar: ");
            String judulLagu = input.nextLine();

            playlistLagu.putarSpesifik(judulLagu);

        } else if (pilihan == 2) {
            Playlist playlistFilm = new Film();

            // Mengisi data film
            playlistFilm.tambah("The Chronicles of Narnia: Prince Caspian", "High / Epic Fantasy");
            playlistFilm.tambah("Tangled", "Disney / Princess / Kingdom");
            playlistFilm.tambah("Train to Busan", "Horror / Action");

            // Tampilkan daftar
            System.out.println("\n=== DAFTAR WATCHLIST FILM ===");
            playlistFilm.tampilkanDaftar();

            // User memasukkan judul yang ingin diputar
            System.out.print("\nMasukkan judul film yang ingin diputar: ");
            String judulFilm = input.nextLine();

            // Putar film dan tampilkan film berikutnya
            playlistFilm.putarSpesifik(judulFilm);

        } else {
            System.out.println("Pilihan tidak valid!");
        }

        input.close();
    }
}