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
 * Class ini dikerjakan oleh: MOCHAMMAD DIMAS EDITIYA - 2902860974
 */

// Admin bisa menambah lagu baru dan melihat daftar lagu.
// Method lihatDaftarLagu() tidak ditulis ulang di sini karena sudah ada di User (inheritance).
public class Admin extends User {
    public Admin(String nama, Playlist playlist) {
        super(nama, playlist);
    }

    // Override hak akses Admin
    @Override
    public void tampilkanAkses() {
        System.out.println("[ADMIN] " + getNama() + ": bisa menambah lagu baru dan melihat daftar lagu.");
    }

    // Menambah lagu baru ke playlist.
    // Semua data divalidasi dulu, lalu hasilnya dikembalikan sebagai pesan
    // supaya Main tinggal menampilkannya.
    public String tambahLagu(String judul, String artis, double durasi) {
        if (judul == null || judul.trim().isEmpty()) {
            return "Judul tidak boleh kosong.";
        }
        if (artis == null || artis.trim().isEmpty()) {
            return "Artis tidak boleh kosong.";
        }
        if (durasi <= 0) {
            return "Durasi harus lebih dari 0 menit.";
        }
        if (cariLagu(judul.trim()) != null) {
            return "Lagu \"" + judul.trim() + "\" sudah ada di playlist.";
        }
        // tambahLagu() di Playlist mengembalikan false kalau array sudah penuh.
        if (!getPlaylist().tambahLagu(new Lagu(judul.trim(), artis.trim(), durasi))) {
            return "Playlist sudah penuh, lagu tidak bisa ditambahkan.";
        }
        return "Lagu \"" + judul.trim() + "\" berhasil ditambahkan.";
    }

    // Mengecek judul yang sama (tidak peduli huruf besar/kecil) supaya tidak ada data ganda.
    private Lagu cariLagu(String judul) {
        for (int i = 0; i < getPlaylist().getJumlah(); i++) {
            if (getPlaylist().getLagu(i).getJudul().equalsIgnoreCase(judul)) {
                return getPlaylist().getLagu(i);
            }
        }
        return null;
    }
}
