// Menempatkan kelas ini di package org.example agar sesuai struktur folder Maven
package org.example;

// Kelas utama untuk menghitung hasil nilai kuis Andi
public class Soal2 {

    // Batas minimal rata-rata supaya Andi bisa dinyatakan lulus
    private static final double BATAS_LULUS = 70.0;

    // Method tambahan untuk menerjemahkan rata-rata angka menjadi predikat huruf
    private static String tentukanPredikat(double rataRata) {
        // Rata-rata 85 ke atas masuk kategori sangat baik (A)
        if (rataRata >= 85.0) {
            // Kembalikan predikat A
            return "A";
        // Rentang 75 sampai di bawah 85 masuk kategori baik (B)
        } else if (rataRata >= 75.0) {
            // Kembalikan predikat B
            return "B";
        // Rentang 70 sampai di bawah 75 masih lulus dengan kategori cukup (C)
        } else if (rataRata >= 70.0) {
            // Kembalikan predikat C
            return "C";
        // Rentang 60 sampai di bawah 70 perlu perbaikan (D)
        } else if (rataRata >= 60.0) {
            // Kembalikan predikat D
            return "D";
        // Di bawah 60 masuk kategori kurang (E)
        } else {
            // Kembalikan predikat E
            return "E";
        }
    }

    // Program utama mulai dijalankan dari sini
    public static void main(String[] args) {
        // Simpan kelima nilai kuis Andi dalam satu array supaya bisa dihitung pakai loop
        int[] nilaiKuis = {70, 85, 90, 60, 75};

        // Mulai total dari 0 agar bisa ditambah satu per satu saat perulangan
        int totalNilai = 0;
        // Isi nilai awal tertinggi dengan elemen pertama supaya pembandingannya akurat
        int nilaiTertinggi = nilaiKuis[0];
        // Isi nilai awal terendah juga dengan elemen pertama agar tidak keliru dibanding 0
        int nilaiTerendah = nilaiKuis[0];

        // Cek semua isi array satu per satu untuk menjumlahkan sekaligus cari max dan min
        for (int i = 0; i < nilaiKuis.length; i++) {
            // Tambahkan nilai kuis saat ini ke total keseluruhan
            totalNilai += nilaiKuis[i];

            // Kalau nilai sekarang lebih besar dari rekor tertinggi, ganti nilai tertingginya
            if (nilaiKuis[i] > nilaiTertinggi) {
                // Simpan nilai baru sebagai yang paling tinggi
                nilaiTertinggi = nilaiKuis[i];
            }

            // Kalau nilai sekarang lebih kecil dari rekor terendah, ganti nilai terendahnya
            if (nilaiKuis[i] < nilaiTerendah) {
                // Simpan nilai baru sebagai yang paling rendah
                nilaiTerendah = nilaiKuis[i];
            }
        }

        // Ubah total ke double dulu supaya angka di belakang koma tidak hilang saat dibagi
        double rataRata = (double) totalNilai / nilaiKuis.length;

        // Variabel untuk menyimpan hasil akhir lulus atau remedial
        String status;
        // Bandingkan rata-rata Andi dengan batas kelulusan 70
        if (rataRata >= BATAS_LULUS) {
            // Rata-rata memenuhi syarat minimal, berarti Andi lulus
            status = "Lulus";
        } else {
            // Rata-rata masih di bawah 70, jadi Andi harus remedial
            status = "Remedial";
        }

        // Ambil predikat huruf sebagai info tambahan dari rata-rata nilai
        String predikat = tentukanPredikat(rataRata);

        // Tampilkan hasil rata-rata kuis Andi
        System.out.println("Rata-rata      : " + rataRata);
        // Tampilkan nilai kuis paling tinggi yang didapat Andi
        System.out.println("Nilai tertinggi: " + nilaiTertinggi);
        // Tampilkan nilai kuis paling rendah yang didapat Andi
        System.out.println("Nilai terendah : " + nilaiTerendah);
        // Tampilkan status kelulusan Andi
        System.out.println("Status         : " + status);
        // Tampilkan predikat huruf sebagai tambahan evaluasi
        System.out.println("Predikat       : " + predikat);
    }
}
