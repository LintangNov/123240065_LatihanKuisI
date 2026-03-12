
package latkuis;

public class KopiRegular extends PesananKopi {

    public KopiRegular(int hargaDasar, Pelanggan pelanggan)throws DataPesananTidakValidException {
        super(hargaDasar, pelanggan);
    }
    
    @Override
    public int hitungTotalHarga(){
        return hargaDasar;
    }
    
}
