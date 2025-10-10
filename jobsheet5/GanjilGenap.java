import java.util.Scanner;

public class GanjilGenap {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.println("Masukkan Angka: ");
        int Angka = sc.nextInt();

        if (Angka % 2 == 0){
            System.out.println("Genap");
        } else {
            System.out.println("Ganjil");
        }
        sc.close();
    }
}
