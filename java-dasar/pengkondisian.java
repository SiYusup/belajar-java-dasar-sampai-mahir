public class pengkondisian {
    // Pengkondisian dalam Java digunakan untuk membuat keputusan berdasarkan kondisi tertentu. Berikut adalah beberapa contoh pengkondisian yang umum digunakan dalam Java:
    public static void main(String[] args) {
        // Contoh penggunaan if-else
        int angka = 10;
        if (angka > 0) {
            System.out.println("Angka positif");
        } else if (angka < 0) {
            System.out.println("Angka negatif");
        } else {
            System.out.println("Angka nol");
        }

        // Contoh penggunaan switch-case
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
    }
}
