public class perulangan {
    // Perulangan adalah sebuah konsep dalam pemrograman yang memungkinkan kita untuk menjalankan sekelompok perintah secara berulang-ulang. Dalam Java, terdapat beberapa jenis perulangan, yaitu for, while, dan do-while. Berikut adalah contoh penggunaan masing-masing jenis perulangan:
    public static void main(String[] args) {
        // Contoh penggunaan for loop
        System.out.println("Contoh For Loop:");
        for (int i = 0; i < 5; i++) {
            System.out.println("Perulangan ke-" + i);
        }

        // Contoh penggunaan while loop
        System.out.println("\nContoh While Loop:");
        int j = 0;
        while (j < 5) {
            System.out.println("Perulangan ke-" + j);
            j++;
        }

        // Contoh penggunaan do-while loop
        System.out.println("\nContoh Do-While Loop:");
        int k = 0;
        do {
            System.out.println("Perulangan ke-" + k);
            k++;
        } while (k < 5);
    }
}
