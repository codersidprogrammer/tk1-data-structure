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
 * Class ini dikerjakan oleh: ERY SADEWO - 2802645393
 */

// Member bisa melihat dan mencari lagu dan menghitung rata-rata durasi.
public class Member extends User { // extends ini untuk membuat kelas ini bisa menggunakan kelas induknya User. jadi otomatis punya atribut dan method milik induknya User
    public Member(String nama, Playlist playlist) {
        super(nama, playlist);
    }

    // Override hak akses Member
    @Override
    public void tampilkanAkses() {
        System.out.println("[MEMBER] " + getNama() + ": bisa melihat daftar, mencari lagu, dan menghitung rata-rata durasi.");
    }

    // Mencari lagu berdasarkan judul.
    public Lagu cariLagu(String judul) {
        for (int i = 0; i < getPlaylist().getJumlah(); i++) {
            if (getPlaylist().getLagu(i).getJudul().equalsIgnoreCase(judul)) { // ini untuk membuat sistem tidak peduli huruf besar/kecil.
                return getPlaylist().getLagu(i);
            }
        }
        return null;
    }

    // Menampilkan detail lagu tertentu hasil pencarian
    public void lihatDetailLagu(String judul) {
        Lagu hasil = cariLagu(judul);
        if (hasil == null) {
            System.out.println("Lagu \"" + judul + "\" tidak ditemukan.");
        } else {
            System.out.println("Lagu ditemukan:");
            hasil.tampilkanInfo();
        }
    }

    // Menghitung rata-rata durasi semua lagu: total durasi / jumlah lagu
    public double hitungRataRataDurasi() {
        if (getPlaylist().getJumlah() == 0) {
            return 0;
        }
        double total = 0;
        for (int i = 0; i < getPlaylist().getJumlah(); i++) {
            total += getPlaylist().getLagu(i).getDurasi();
        }
        return total / getPlaylist().getJumlah();
    }
}