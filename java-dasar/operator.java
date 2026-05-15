public class operator {
    // Operator adalah simbol atau karakter khusus yang digunakan untuk melakukan operasi pada satu atau lebih operand. Berikut adalah beberapa contoh operator dalam Java:
    public static void main(String[] args) {
        // Operator Aritmatika
        int a = 10;
        int b = 5;
        System.out.println("Penjumlahan: " + (a + b)); // Output: 15
        System.out.println("Pengurangan: " + (a - b)); // Output: 5
        System.out.println("Perkalian: " + (a * b)); // Output: 50
        System.out.println("Pembagian: " + (a / b)); // Output: 2
        System.out.println("Sisa Bagi: " + (a % b)); // Output: 0

        // Operator Perbandingan
        System.out.println("Apakah a lebih besar dari b? " + (a > b)); // Output: true
        System.out.println("Apakah a lebih kecil dari b? " + (a < b)); // Output: false
        System.out.println("Apakah a sama dengan b? " + (a == b)); // Output: false
        System.out.println("Apakah a tidak sama dengan b? " + (a != b)); // Output: true

        // Operator Logika
        boolean x = true;
        boolean y = false;
        System.out.println("x AND y: " + (x && y)); // Output: false
        System.out.println("x OR y: " + (x || y)); // Output: true
        System.out.println("NOT x: " + (!x)); // Output: false

        // Operator Penugasan
        int c = 10;
        c += 5; // c sekarang menjadi 15
        System.out.println("c setelah penambahan: " + c); // Output: 15

        // Operator Increment dan Decrement
        int e = 10;
        e++; // e sekarang menjadi 11
        System.out.println("e setelah increment: " + e); // Output: 11
        e--; // e sekarang menjadi 10
        System.out.println("e setelah decrement: " + e); // Output: 10

        // Operator Ternary
        int nilai = 85;
        String status = (nilai >= 75) ? "Lulus" : "Tidak Lulus";
        System.out.println("Status: " + status); // Output: Lulus
    }
}
