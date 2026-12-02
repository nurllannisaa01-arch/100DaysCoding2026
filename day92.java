import java.util.Scanner;

public class day92 {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka desimal: ");
        double angka = input.nextDouble();

        System.out.println("Angka awal: " + angka);
        System.out.println("Hasil Ceil: " + Math.ceil(angka));
        System.out.println("Hasil Floor: " + Math.floor(angka));
        System.out.println("Hasil Round: " + Math.round(angka));

        input.close();
    }
}
