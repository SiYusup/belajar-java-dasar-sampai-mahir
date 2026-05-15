public class pemilihan {
    // Switrch case adalah sebuah struktur kontrol yang memungkinkan kita untuk memilih salah satu dari beberapa blok kode yang akan dieksekusi berdasarkan nilai dari sebuah variabel. Berikut adalah contoh penggunaan switch case dalam Java:
    public static void main(String[] args) {
        int hari = 3;
        switch (hari) {
            case 1:
                System.out.println("Senin");
                break;
            case 2:
                System.out.println("Selasa");
                break;
            case 3:
                System.out.println("Rabu");
                break;
            case 4:
                System.out.println("Kamis");
                break;
            case 5:
                System.out.println("Jumat");
                break;
            case 6:
                System.out.println("Sabtu");
                break;
            case 7:
                System.out.println("Minggu");
                break;
            default:
                System.out.println("Hari tidak valid");
        }

        // Contoh penggunaan switch case dengan yield (Java 14 ke atas)
        String namaHari = switch (hari) {
            case 1 -> "Senin";
            case 2 -> "Selasa";
            case 3 -> "Rabu";
            case 4 -> "Kamis";
            case 5 -> "Jumat";
            case 6 -> "Sabtu";
            case 7 -> "Minggu";
            default -> "Hari tidak valid";
        };
        
        System.out.println(namaHari);
    }
}
