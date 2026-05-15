public class method {
    // Method adalah sebuah blok kode yang dirancang untuk melakukan tugas tertentu. Method dapat dipanggil untuk menjalankan kode yang ada di dalamnya. Berikut adalah contoh penggunaan method dalam Java:
    public static void main(String[] args) {
        // Membuat method 
        
    }

    // Contoh method untuk menjumlahkan dua angka
    public static int tambah(int a, int b) {
        return a + b;
    }

    // Contoh method untuk mencetak pesan
    public static void cetakPesan(String pesan) {
        System.out.println(pesan);
    }

    // Method overloading (method dengan nama yang sama tetapi parameter yang berbeda)
    public static int tambah(int a, int b, int c) {
        return a + b + c;
    }

    // Method dengan parameter variabel (varargs)
    public static int tambah(int... angka) {
        int total = 0;
        for (int num : angka) {
            total += num;
        }
        return total;
    }

    // Method rekursif (method yang memanggil dirinya sendiri)
    public static int faktorial(int n) {
        if (n == 0) {
            return 1;
        } else {
            return n * faktorial(n - 1);
        }
    }

    // Method dengan nilai kembali (return type)
    public static String salam(String nama) {
        return "Halo, " + nama + "!";
    }

    // Method tanpa nilai kembali (void)
    public static void tampilkanSalam(String nama) {
        System.out.println("Selamat datang, " + nama + "!");
    }
}
