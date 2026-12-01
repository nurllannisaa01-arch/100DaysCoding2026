import java.util.Scanner;

public class day91 {
    
    static int hitungLuas(int panjang, int lebar) {
        int luas = panjang * lebar;
        return luas;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan panjang: ");
        int panjang = input.nextInt();

        System.out.print("Masukkan lebar: ");
        int lebar = input.nextInt();

        int hasil = hitungLuas(panjang, lebar);

        System.out.println("Luas persegi panjang: " + hasil);
    }
}
