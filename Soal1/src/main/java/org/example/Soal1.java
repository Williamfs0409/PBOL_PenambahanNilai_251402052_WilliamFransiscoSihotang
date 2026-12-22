// Menempatkan kelas ini di package org.example agar sesuai struktur folder Maven
package org.example;

// Pakai Locale supaya nanti pemisah ribuan bisa otomatis pakai titik gaya Indonesia
import java.util.Locale;
// Pakai Scanner karena jumlah kopi dan teh perlu diinput langsung oleh kasir
import java.util.Scanner;

// Kelas utama untuk program kasir Warung Kopi Bu Sari
public class Soal1 {

    // Harga satuan kopi disimpan sebagai konstanta supaya gampang diubah kalau suatu saat naik
    private static final int HARGA_KOPI = 5000;
    // Harga satuan teh dipisah jadi konstanta agar rumusnya tetap rapi dan jelas
    private static final int HARGA_TEH = 3000;
    // Batas minimal belanja untuk dapat potongan harga sesuai ketentuan warung
    private static final int MINIMAL_DISKON = 50000;
    // Besar potongan 10% disimpan di konstanta biar tidak ada angka mentah di rumus
    private static final int PERSEN_DISKON = 10;

    // Method ini dipakai untuk menjaga agar input jumlah gelas valid dan tidak bikin program error
    private static int bacaJumlahValid(Scanner scanner, String label) {
        // Ulangi terus sampai pengguna memasukkan angka yang benar
        while (true) {
            // Tampilkan label di baris yang sama supaya kursor input rapi di sebelahnya
            System.out.print(label);
            // Cek dulu apakah yang diketik benar-benar angka bulat
            if (scanner.hasNextInt()) {
                // Ambil angka jumlah gelas yang diketik pengguna
                int jumlah = scanner.nextInt();
                // Jumlah pembelian tidak masuk akal kalau minus, jadi harus 0 ke atas
                if (jumlah >= 0) {
                    // Input sudah aman, langsung kembalikan nilainya
                    return jumlah;
                }
                // Minta input ulang karena jumlah gelas tidak boleh negatif
                System.out.println("Input tidak valid: jumlah tidak boleh negatif. Silakan ulangi.");
            } else {
                // Buang input huruf/simbol yang salah supaya loop tidak macet
                scanner.next();
                // Ingatkan pengguna agar hanya mengetik angka bulat
                System.out.println("Input tidak valid: masukkan bilangan bulat. Silakan ulangi.");
            }
        }
    }

    // Ubah angka biasa jadi format Rupiah bertitik ribuan supaya lebih enak dibaca di struk
    private static String formatRupiah(int nominal) {
        // Locale "id", "ID" otomatis memberi tanda titik di setiap ribuan
        return String.format(new Locale("id", "ID"), "Rp%,d", nominal);
    }

    // Program utama mulai berjalan dari sini
    public static void main(String[] args) {
        // Buat Scanner untuk membaca ketikan dari keyboard
        Scanner scanner = new Scanner(System.in);

        // Minta jumlah kopi yang dibeli sekaligus cek validitas inputnya
        int jumlahKopi = bacaJumlahValid(scanner, "Jumlah kopi : ");
        // Minta jumlah teh yang dibeli sekaligus cek validitas inputnya
        int jumlahTeh = bacaJumlahValid(scanner, "Jumlah teh  : ");

        // Subtotal kopi didapat dari jumlah gelas dikali harga per gelasnya
        int totalKopi = jumlahKopi * HARGA_KOPI;
        // Subtotal teh didapat dari jumlah gelas dikali harga per gelasnya
        int totalTeh = jumlahTeh * HARGA_TEH;
        // Gabungkan subtotal kopi dan teh jadi total harga sebelum diskon
        int totalHarga = totalKopi + totalTeh;

        // Siapkan variabel diskon untuk menampung potongan jika syarat terpenuhi
        int diskon;
        // Cek apakah total belanja sudah mencapai Rp50.000 atau lebih
        if (totalHarga >= MINIMAL_DISKON) {
            // Hitung diskon 10% dengan pembagian bulat agar hasilnya bersih tanpa koma
            diskon = (totalHarga * PERSEN_DISKON) / 100;
        } else {
            // Belum mencapai batas minimal, jadi tidak dapat potongan
            diskon = 0;
        }

        // Total bayar adalah harga awal dikurangi potongan diskon
        int totalBayar = totalHarga - diskon;

        // Tampilkan total harga sebelum dipotong diskon
        System.out.println("Total harga : " + formatRupiah(totalHarga));
        // Tampilkan besar potongan yang didapat pembeli
        System.out.println("Diskon      : " + formatRupiah(diskon));
        // Tampilkan nominal akhir yang harus dibayar
        System.out.println("Total bayar : " + formatRupiah(totalBayar));

        // Tutup Scanner setelah tidak dipakai agar memori/resource input bersih
        scanner.close();
    }
}
