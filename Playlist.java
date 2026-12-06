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
 * Class ini dikerjakan oleh: ARYA JATI YUDHA PERWIRA - 2902858420
 */

// Menyimpan kumpulan Lagu di dalam array.
public class Playlist {
    private Lagu[] daftarLagu;  // array penyimpan lagu
    private int jumlah;         // jumlah lagu yang sudah tersimpan

    // Constructor untuk menentukan kapasitas maksimal array
    public Playlist(int kapasitas) {
        daftarLagu = new Lagu[kapasitas];
        jumlah = 0; // ini untuk menentukan nilai awalnya itu 0. Jadi jumlah lagu awalnya 0.
    }

    public int getJumlah() { return jumlah; }

    // Mengambil lagu pada indeks tertentu
    public Lagu getLagu(int index) { return daftarLagu[index]; }

    // Menambah lagu ke array. Mengembalikan false kalau array sudah penuh.
    public boolean tambahLagu(Lagu lagu) {
        if (jumlah >= daftarLagu.length) {
            return false;
        }
        daftarLagu[jumlah] = lagu;
        jumlah++;
        return true;
    }
}
