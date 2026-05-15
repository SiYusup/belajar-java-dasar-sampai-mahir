public class nonprimitif {
    // Tipe data non-primitif adalah tipe data yang tidak langsung menyimpan nilai, tetapi menyimpan referensi ke objek yang menyimpan nilai. Contoh tipe data non-primitif di Java adalah String, Array, dan Class. Berikut adalah contoh penggunaan tipe data non-primitif dalam Java:
    public static void main(String[] args) {
        // Contoh penggunaan String
        String nama = "Alice";
        System.out.println("Nama: " + nama);

        // Contoh penggunaan Array
        int[] angka = {10, 20, 30, 40, 50};
        System.out.println("Nilai array:");
        for (int i = 0; i < angka.length; i++) {
            System.out.println("Indeks " + i + ": " + angka[i]);
        }

        // Contoh penggunaan Class
        Person person1 = new Person("John", 25);
        System.out.println("Nama: " + person1.getName());
        System.out.println("Umur: " + person1.getAge());
    }
}

class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}