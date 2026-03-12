
package latkuis;
import java.util.ArrayList;
import java.util.Scanner;

public class LatKuis {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<PesananKopi> listPesanan = new ArrayList<>();
        
        int pilihan = 0;
        do {            
            System.out.println("=== SISTEM KASIR KOPIKITA ===");
            System.out.println("1. Tambah Pesanan");
            System.out.println("2. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();
            
            switch (pilihan) {
                case 1:
                    String nama;
                    String noMejaStr;
                    System.out.println("---- Data Pelanggan ----");
                    System.out.print("Nama          : "); nama = input.nextLine();
                    System.out.print("Nomor Meja    : ");
                    noMejaStr = input.nextLine();
                    
                    try {
                        if (!noMejaStr.matches("[0-9]+")) {
                            throw new DataPesananTidakValidException("Nomor meja harus berisi angka!");
                        }
                        
                        int noMeja = Integer.parseInt(noMejaStr);
                        Pelanggan pelanggan = new Pelanggan(nama, noMeja);
                        System.out.println("Input Data Pelanggan Sukses");

                        int hargaDasar;
                        int pilihKopi;
                        
                        PesananKopi pesanan;
                        System.out.println("--- Data Pesanan ---");
                        System.out.print("Harga Dasar   : ");
                        hargaDasar = input.nextInt();
                        input.nextLine();
                        System.out.print("Jenis Kopi (1. Regular / 2. Spesial): ");
                        pilihKopi = input.nextInt();
                        input.nextLine();

                        if (pilihKopi == 1){
                            pesanan = new KopiRegular(hargaDasar, pelanggan);
                        } else {
                            pesanan = new KopiSpecial(pelanggan, hargaDasar);
                        }

                        listPesanan.add(pesanan);
                        System.out.println("Input Pesanan Sukses");
                    } catch (DataPesananTidakValidException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    
                    
                    
                    break;
                case 2:
                    System.out.println("====== REKAP PESANAN ======");
                    for (PesananKopi psn : listPesanan){
                        System.out.println("Pelanggan   : " + psn.pelanggan.getNama());
                        System.out.println("Pesanan     : " + psn.namaKopi);
                        System.out.println("Total       : " + psn.hitungTotalHarga());
                        
                        if(psn instanceof Refill){
                            System.out.print("Refill      : ");
                            ((Refill) psn).cetakInfoRefill();
                        } else {
                            System.out.println("Refill      : -");
                        }
                        System.out.println("");
                    }
                    
                    break;
                default:
                    throw new AssertionError();
            }
        } while (pilihan != 2);
    }
    
}
