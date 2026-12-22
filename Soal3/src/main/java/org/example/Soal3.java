// Menempatkan kelas ini di package org.example agar sesuai struktur folder Maven
package org.example;

// Pakai Locale supaya format Rupiah otomatis memakai titik sebagai pemisah ribuan
import java.util.Locale;

// Kelas utama untuk program hitung biaya parkir kampus Pak Joko
public class Soal3 {

    // Tarif untuk satu jam pertama sesuai aturan parkir kampus
    private static final int TARIF_JAM_PERTAMA = 3000;
    // Tambahan biaya untuk setiap jam setelah jam pertama
    private static final int TARIF_JAM_BERIKUTNYA = 2000;
    // Batas tarif tertinggi dalam sehari supaya pengendara tidak bayar berlebihan
    private static final int BIAYA_MAKSIMAL = 15000;

    // Method khusus untuk menghitung biaya parkir supaya bisa dipanggil berulang untuk tiap motor
    public static int hitungBiaya(int jam) {
        // Jaga-jaga kalau durasi 0 atau negatif, langsung anggap biayanya 0
        if (jam <= 0) {
            // Hentikan perhitungan lebih awal karena tidak ada jam parkir yang dihitung
            return 0;
        }

        // Variabel untuk menampung hasil hitung biaya sebelum dicek batas maksimalnya
        int biaya;
        // Kalau cuma parkir 1 jam, cukup kena tarif jam pertama saja
        if (jam == 1) {
            // Pakai tarif dasar jam pertama tanpa tambahan
            biaya = TARIF_JAM_PERTAMA;
        } else {
            // Jam pertama Rp3.000, lalu sisa jamnya dikali Rp2.000 per jam
            biaya = TARIF_JAM_PERTAMA + (jam - 1) * TARIF_JAM_BERIKUTNYA;
        }

        // Cek apakah hasil hitungannya melewati batas maksimal harian Rp15.000
        if (biaya > BIAYA_MAKSIMAL) {
            // Kunci biayanya di Rp15.000 karena tidak boleh lebih dari batas harian
            biaya = BIAYA_MAKSIMAL;
        }

        // Kembalikan biaya parkir akhir ke bagian yang memanggil method ini
        return biaya;
    }

    // Ubah angka biaya ke format Rupiah supaya tampilan output lebih rapi
    private static String formatRupiah(int nominal) {
        // Format angka dengan pemisah ribuan titik ala Indonesia
        return String.format(new Locale("id", "ID"), "Rp%,d", nominal);
    }

    // Program utama mulai dijalankan dari sini
    public static void main(String[] args) {
        // Kumpulkan durasi parkir ketiga motor di array biar gampang diproses pakai loop
        int[] durasiMotor = {1, 4, 10};

        // Mulai dari 0 untuk menampung gabungan biaya dari ketiga motor
        int totalPendapatan = 0;

        // Ulangi pemanggilan method hitungBiaya untuk masing-masing motor tanpa menyalin kode
        for (int i = 0; i < durasiMotor.length; i++) {
            // Ambil lama parkir motor pada urutan saat ini
            int jamParkir = durasiMotor[i];
            // Hitung biaya motor ini lewat method hitungBiaya dengan parameter jam yang sesuai
            int biayaParkir = hitungBiaya(jamParkir);
            // Tambahkan biaya motor ini ke total pendapatan Pak Joko
            totalPendapatan += biayaParkir;
            // Tambah satu spasi ekstra untuk durasi 1 digit biar tanda titik duanya tetap sejajar
            String spasiPerataan = (jamParkir < 10) ? " " : "";
            // Tampilkan nomor motor, lama parkir, dan biayanya dalam satu baris rapi
            System.out.printf("Motor %d (%d jam)%s : %s%n", (i + 1), jamParkir, spasiPerataan, formatRupiah(biayaParkir));
        }

        // Tampilkan total seluruh pendapatan dari ketiga motor
        System.out.println("Total pendapatan : " + formatRupiah(totalPendapatan));
    }
}