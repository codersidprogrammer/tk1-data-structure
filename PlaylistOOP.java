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
 */

import java.util.Scanner;

// Class utama untuk menjalankan program: pilih peran, lalu masuk ke menu sesuai hak aksesnya.
public class PlaylistOOP {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Kapasitas array ditentukan di sini, ukuran maksimal 20 lagu.
        Playlist playlist = new Playlist(20);

        // Data awal supaya playlist tidak kosong saat program dijalankan.
        isiContohLagu(playlist);

        System.out.println("=========================================");
        System.out.println(" SISTEM MANAJEMEN PLAYLIST MUSIK");
        System.out.println(" Tugas Kelompok 1 - COSC6025 - Group 6");
        System.out.println("=========================================");
        System.out.println("Pilih peran:");
        System.out.println("  1. Admin");
        System.out.println("  2. Member");
        System.out.print("Pilihan (1/2): ");

        String pilihan = input.nextLine().trim();

        // Polymorphism: variabel bertipe User bisa diisi Admin atau Member.
        User pengguna;
        if (pilihan.equals("1")) {
            System.out.print("Masukkan nama admin: ");
            pengguna = new Admin(bacaNama(input), playlist);
        } else if (pilihan.equals("2")) {
            System.out.print("Masukkan nama member: ");
            pengguna = new Member(bacaNama(input), playlist);
        } else {
            System.out.println("Pilihan tidak valid. Program dihentikan.");
            input.close();
            return;
        }

        System.out.println();
        pengguna.tampilkanAkses();
        System.out.println();

        // instanceof untuk menentukan menu mana yang ditampilkan sesuai peran.
        if (pengguna instanceof Admin) {
            menuAdmin((Admin) pengguna, input);
        } else {
            menuMember((Member) pengguna, input);
        }

        input.close();
        System.out.println("Terima kasih, program selesai.");
    }

    // Menu Admin: lihat daftar lagu dan tambah lagu.
    private static void menuAdmin(Admin admin, Scanner input) {
        boolean jalan = true;
        while (jalan) {
            System.out.println("--- MENU ADMIN ---");
            System.out.println("1. Lihat daftar lagu");
            System.out.println("2. Tambah lagu");
            System.out.println("0. Keluar");
            System.out.print("Pilihan: ");
            String pilihan = input.nextLine().trim();
            System.out.println();

            switch (pilihan) {
                case "1":
                    admin.lihatDaftarLagu();
                    break;
                case "2":
                    System.out.print("Judul lagu  : ");
                    String judul = input.nextLine();
                    System.out.print("Artis       : ");
                    String artis = input.nextLine();
                    System.out.print("Durasi (menit): ");
                    Double durasi = bacaDurasi(input);
                    if (durasi == null) {
                        break; // input bukan angka, pesan sudah ditampilkan
                    }
                    System.out.println(admin.tambahLagu(judul, artis, durasi));
                    break;
                case "0":
                    jalan = false;
                    continue;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
            System.out.println();
        }
    }

    // Menu Member: lihat daftar, cari lagu, dan hitung rata-rata durasi.
    private static void menuMember(Member member, Scanner input) {
        boolean jalan = true;
        while (jalan) {
            System.out.println("--- MENU MEMBER ---");
            System.out.println("1. Lihat daftar lagu");
            System.out.println("2. Cari lagu");
            System.out.println("3. Hitung rata-rata durasi");
            System.out.println("0. Keluar");
            System.out.print("Pilihan: ");
            String pilihan = input.nextLine().trim();
            System.out.println();

            switch (pilihan) {
                case "1":
                    member.lihatDaftarLagu();
                    break;
                case "2":
                    System.out.print("Judul lagu yang dicari: ");
                    member.lihatDetailLagu(input.nextLine().trim());
                    break;
                case "3":
                    if (member.getJumlahLagu() == 0) {
                        System.out.println("Playlist masih kosong, rata-rata durasi belum bisa dihitung.");
                    } else {
                        System.out.printf("Rata-rata durasi: %.2f menit (%d lagu)%n",
                                member.hitungRataRataDurasi(), member.getJumlahLagu());
                    }
                    break;
                case "0":
                    jalan = false;
                    continue;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
            System.out.println();
        }
    }

    // Membaca nama pengguna. Diulang terus sampai nama tidak kosong.
    private static String bacaNama(Scanner input) {
        String nama = input.nextLine().trim();
        while (nama.isEmpty()) {
            System.out.print("Nama tidak boleh kosong. Masukkan lagi: ");
            nama = input.nextLine().trim();
        }
        return nama;
    }

    // Membaca durasi dari input. Mengembalikan null kalau bukan angka.
    private static Double bacaDurasi(Scanner input) {
        String teks = input.nextLine().trim();
        try {
            // Koma diubah jadi titik supaya "3,5" tetap terbaca.
            return Double.parseDouble(teks.replace(',', '.'));
        } catch (NumberFormatException e) {
            System.out.println("Durasi harus berupa angka. Contoh: 3.5");
            return null;
        }
    }

    // Data contoh supaya playlist langsung ada isinya saat pertama kali dibuka.
    private static void isiContohLagu(Playlist playlist) {
        playlist.tambahLagu(new Lagu("Hati-Hati di Jalan", "Tulus", 4.12));
        playlist.tambahLagu(new Lagu("Melukis Senja", "Budi Doremi", 3.58));
        playlist.tambahLagu(new Lagu("Bertaut", "Nadin Amizah", 4.35));
        playlist.tambahLagu(new Lagu("Runtuh", "Feby Putri & Fiersa Besari", 4.02));
        playlist.tambahLagu(new Lagu("Sial", "Mahalini", 3.47));
    }
}