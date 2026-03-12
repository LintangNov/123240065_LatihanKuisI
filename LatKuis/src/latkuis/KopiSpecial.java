
package latkuis;


public class KopiSpecial extends PesananKopi implements Refill {
    
    public KopiSpecial(Pelanggan pelanggan, int hargaDasar)throws DataPesananTidakValidException {
        super(hargaDasar, pelanggan);
        namaKopi = "Kopi Special";
    }
    
    @Override
    public int hitungTotalHarga(){
        return hargaDasar + 10000;
    }

    @Override
    public void cetakInfoRefill() {
        System.out.println("Gratis Refill Sekali di KopiKita");
    }
    
}
