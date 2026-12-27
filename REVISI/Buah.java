import java.util.Scanner;
public class Buah {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Scanner input2 = new Scanner(System.in);
        
        int banyak_apel, banyak_anggur, banyak_jeruk;
        double harga_total, pembayaran, diskon_belanja, diskon_member,harga_apel, harga_anggur, harga_jeruk;

        diskon_belanja = 1;
        diskon_member = 1;
        
        String nama, member;

        harga_apel = 10000;
        harga_anggur = 15000;
        harga_jeruk = 20000;

        System.out.print("Nama: ");
        nama = input.nextLine();
        
        System.out.print("Apel(kg): ");
        banyak_apel = input.nextInt();
        
        System.out.print("Anggur(kg): ");
        banyak_anggur = input.nextInt();
        
        System.out.print("Jeruk(kg): ");
        banyak_jeruk = input.nextInt();
        
        System.out.print("Uang: ");
        pembayaran = input.nextDouble();
        
        System.out.print("Member(Y/N): ");
        member = input2.nextLine();

    
        harga_total = ((banyak_apel * harga_apel) + (banyak_anggur * harga_anggur) + (banyak_jeruk * harga_jeruk));
        
        if((banyak_apel > 0 && banyak_anggur > 0 && banyak_jeruk > 0) && (pembayaran > 0) && (member.equalsIgnoreCase("Y") || member.equalsIgnoreCase("N"))){
            if(harga_total >= 100000){
                diskon_belanja = harga_total * 0.1;
            }
            else if(harga_total >= 60000 && harga_total <= 100000){
                diskon_belanja = harga_total * 0.05;

            }
            else{
                diskon_belanja = 0;
            }

            
            if(member.equalsIgnoreCase("Y")){
                diskon_member = (harga_total - diskon_belanja) * 0.05;
            }
            else{
                diskon_member = 0;
            }

            if(pembayaran > harga_total){
                System.out.println("Nama: " + nama);
                System.out.println("Banyak Apel: " + banyak_apel);
                System.out.println("Banyak Anggur: " + banyak_anggur);
                System.out.println("Banyak Jeruk: " + banyak_jeruk);
                System.out.println("Uang: " + pembayaran);
                System.out.println("Diskon Belanja: " + diskon_belanja);
                System.out.println("Diskon Member: " + diskon_member);
                System.out.println("harga total: " + (harga_total - diskon_belanja - diskon_member));
                System.out.println("Kembalian: " + (pembayaran - (harga_total - diskon_belanja - diskon_member)));

            }
            else{
                System.out.println("Uang Ga cukup hehe");
            }
        }
        else{
            System.out.println("Tidak Valid");
        }
    }
}
