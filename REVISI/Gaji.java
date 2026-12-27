import java.util.Scanner;
class Gaji {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		String jabatan;
		int kode, jam_kerja, absen, gaji_bersih, upah, potong_gaji, gaji_pokok, potongan;

		gaji_pokok = 0;
		upah = 0;
		potongan = 0;
		jabatan = "";
		potong_gaji = 100000;

		System.out.print("Nama: ");
		String nama = input.nextLine();
		
		System.out.print("Kode(1-3): ");
		kode = input.nextInt();
		
		System.out.print("Jam Kerja(1-70): ");
		jam_kerja = input.nextInt();
		
		System.out.print("Absen(0-5): ");
		absen = input.nextInt();

		if((kode < 4 && kode > 0) && (jam_kerja > 0 && jam_kerja < 71)&&(absen < 6 && absen >= 0)){
			potongan = absen * potong_gaji;
			if(kode==1){
				if(jam_kerja > 40){
					upah = (jam_kerja - 40) * 30000;
				}
				else{
					upah = 0;
				} 
				gaji_pokok = 1200000;
				jabatan = "Admin";
			}
			else if(kode==2){
				if(jam_kerja > 40){
					upah = (jam_kerja - 40) * 40000;
				}
				else{
					upah = 0;
				}
				gaji_pokok = 1500000;
				jabatan = "Teknisi";
			}
			else if(kode==3){
				if(jam_kerja > 40){
					upah = (jam_kerja - 40) * 50000;
				}
				else{
					upah = 0;
				}
				gaji_pokok = 2000000;
				jabatan = "Supervisor";
			}
		}
		else{
			System.out.println("Tidak Valid");
		}

		gaji_bersih = gaji_pokok + upah - potongan;

		System.out.println("Nama: " + nama + " Jabatan: " + jabatan + " jam kerja: " + jam_kerja + " tidak hadir " + absen + " hari");
		System.out.println("gaji pokok: " + gaji_pokok + " upah lembur" + upah + " potongan: " + potongan + " Gaji bersih: " + gaji_bersih);
	}
}
