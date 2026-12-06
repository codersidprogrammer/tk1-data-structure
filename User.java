/*
 * TUGAS KELOMPOK 1 - COSC6025 Data Structures and Algorithm Analysis
 * Sistem Manajemen Playlist Musik (OOP + Array)
 *
 * Identitas Kelompok (Group-6):
 * 1. ARYA JATI YUDHA PERWIRA - 2902858420
 * 2. RESTA FEBYANTO - 2902839062
 * 3. MOCHAMMAD DIMAS EDITIYA - 2902860974
 * 4. MARULI TUA HASIAN SIAGIAN - 2902855702
 * 5. ERY SADEWO - 2802645393
 *
 * Class ini dikerjakan oleh: RESTA FEBYANTO - 2902839062
 */

// Parent class: berisi data dan perilaku yang sama untuk semua pengguna.
public class User {
    private String nama;
    private Playlist playlist; // private (enkapsulasi), diakses lewat getter.

    public User(String nama, Playlist playlist) {
        this.nama = nama;
        this.playlist = playlist;
    }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    // Getter playlist: protected supaya hanya class turunan (Admin dan Member) yang bisa memakainya.
    protected Playlist getPlaylist() { return playlist; }

    // Getter jumlah lagu: public supaya class lain (misalnya PlaylistOOP) tidak perlu mengakses playlist langsung.
    public int getJumlahLagu() { return playlist.getJumlah(); }

    // Ini method yang akan di override oleh class turunannya (polymorphism)
    public void tampilkanAkses() {
        System.out.println(nama);
    }

    // Melihat daftar semua lagu. Ditulis sekali di parent, jadi Admin dan Member sama-sama bisa memakainya (inheritance).
    public void lihatDaftarLagu() {
        System.out.println("Daftar lagu (" + playlist.getJumlah() + " lagu):");
        if (playlist.getJumlah() == 0) {
            System.out.println("(playlist masih kosong)");
            return;
        }
        for (int i = 0; i < playlist.getJumlah(); i++) {
            Lagu l = playlist.getLagu(i);
            System.out.printf("  %d. %s - %s (%.2f menit)%n", i + 1, l.getJudul(), l.getArtis(), l.getDurasi());
            // 2f supaya hanya 2 angka saja di belakang koma, biar tidak terlalu panjang
        }
    }
}