import java.util.Scanner;
public class Gaji_Karyawan {
    public static void main(String[] args) {
        String nama;
        int kode, jam, hari, gaji_bersih;
        
        int upah1, upah2,upah3,gaji;
        int gaji_admin, gaji_teknisi, gaji_supervisor;
        int lembur_admin, lembur_teknisi, lembur_supervisor;
        
        gaji_admin = 1200000;
        gaji_teknisi = 1500000;
        gaji_supervisor = 2000000;
        
        lembur_admin = 30000;
        lembur_teknisi = 40000;
        lembur_supervisor = 50000;

        Scanner input = new Scanner(System.in);

        System.out.print("Nama anda: ");
        nama = input.nextLine();
        
        System.out.print("kode(1-3): ");
        kode = input.nextInt();

        System.out.print("jam kerja(0-70): ");
        jam = input.nextInt();
        
        System.out.print("hari(0-5): ");
        hari = input.nextInt();

        if (hari > 0 && hari <6){
            if(kode == 1){
                if (jam > 40){
                    upah1 = (jam - 40) * lembur_admin;
                    gaji = gaji_admin + upah1 - hari*100000;
                    System.out.println("Nama: " + "Admin " + "gaji pokok: " + gaji_admin + "Upah lembur" + lembur_admin + "Potongan: " + "100000" + "gaji bersih: " + gaji);
                }
                else{
                    upah1 = 0;
                    gaji = gaji_admin + upah1 - hari*100000;
                    System.out.println("Nama: " + "Admin " + "gaji pokok: " + gaji_admin + "Upah lembur" + lembur_admin + "Potongan: " + "100000" + "gaji bersih: " + gaji);
                }
            }
    
            else if(kode == 2){
                if (jam > 40){
                    upah2 = (jam - 40) * lembur_teknisi;
                    gaji = gaji_teknisi + upah2 - hari*100000;
                    System.out.println("Nama: " + "Teknisi " + "gaji pokok: " + gaji_teknisi + "Upah lembur" + lembur_teknisi + "Potongan: " + "100000" + "gaji bersih: " + gaji);
                }
                else{
                    upah2 = 0;
                    gaji = gaji_teknisi + upah2 - hari*100000;
                    System.out.println("Nama: " + "Teknisi " + "gaji pokok: " + gaji_teknisi + "Upah lembur" + lembur_teknisi + "Potongan: " + "100000" + "gaji bersih: " + gaji);                
                }
    
            }
            else if(kode == 3){
                if (jam > 40){
                    upah3 = (jam - 40) * lembur_supervisor;
                    gaji = gaji_supervisor + upah3 - hari*100000;
                    System.out.println("Nama: " + "Supervisor " + "gaji pokok: " + gaji_supervisor + "Upah lembur" + lembur_supervisor + "Potongan: " + "100000" + "gaji bersih: " + gaji);            
                }
                else{
                    upah3 = 0;
                    gaji = gaji_supervisor + upah3 - hari*100000;
                    System.out.println("Nama: " + "Supervisor " + "gaji pokok: " + gaji_supervisor + "Upah lembur" + lembur_supervisor + "Potongan: " + "100000" + "gaji bersih: " + gaji);            
                }
            }
            else{
                System.out.println("tidak valid");
            }
        }
        else{
            System.out.println("Tidak Valid");
        }
        







    }
}
