public class string {
    // String adalah tipe data yang digunakan untuk menyimpan teks. String di Java adalah objek yang tidak dapat diubah (immutable). Berikut adalah beberapa contoh penggunaan String dalam Java:
    public static void main(String[] args) {
        // Membuat String
        String nama = "Alice";
        String salam = "Hello, " + nama + "!";

        // Menampilkan String
        System.out.println(salam);

        // Menggabungkan String
        String namaDepan = "John";
        String namaBelakang = "Doe";
        String namaLengkap = namaDepan + " " + namaBelakang;
        System.out.println("Nama Lengkap: " + namaLengkap);

        // Mengakses karakter dalam String
        char hurufPertama = nama.charAt(0);
        System.out.println("Huruf pertama dari nama: " + hurufPertama);

        // Panjang String
        int panjangNama = nama.length();
        System.out.println("Panjang nama: " + panjangNama);

        // Mengubah huruf menjadi besar atau kecil
        String namaUpperCase = nama.toUpperCase();
        String namaLowerCase = nama.toLowerCase();
        System.out.println("Nama dalam huruf besar: " + namaUpperCase);
        System.out.println("Nama dalam huruf kecil: " + namaLowerCase);
    }
}
