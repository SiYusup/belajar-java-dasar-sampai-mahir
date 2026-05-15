public class array {
    // Array adalah tipe data yang dapat menyimpan banyak nilai dalam satu variabel
    // Array memiliki indeks yang dimulai dari 0
    // Cara membuat array di Java
    public static void main(String[] args) {
        // Membuat array dengan tipe data int dan panjang 5
        int[] angka = new int[5];

        // Mengisi nilai ke dalam array
        angka[0] = 10;
        angka[1] = 20;
        angka[2] = 30;
        angka[3] = 40;
        angka[4] = 50;

        // Menampilkan nilai array menggunakan loop
        System.out.println("Nilai array:");
        for (int i = 0; i < angka.length; i++) {
            System.out.println("Indeks " + i + ": " + angka[i]);
        }

        // Membuat array dengan tipe data String dan langsung mengisi nilai
        String[] nama = {"Alice", "Bob", "Charlie", "David", "Eve"};
        System.out.println("Nilai array String:");
        for (int i = 0; i < nama.length; i++) {
            System.out.println("Indeks " + i + ": " + nama[i]);
        }
    }
}
