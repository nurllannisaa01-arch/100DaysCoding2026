import java.util.Scanner;

public class day90 {
    static void sapa(String nama) {
        System.out.println("Halo, " + nama);
        System.out.println("Selamat belajar Java!");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama: ");
        String nama = input.nextLine();

        sapa(nama);
    }
}
