

package latkuis;

public abstract class PesananKopi {
    String namaKopi;
    int hargaDasar;
    Pelanggan pelanggan;

    public PesananKopi (int hargaDasar, Pelanggan pelanggan)throws DataPesananTidakValidException {
        if (hargaDasar <= 0) {
            throw new DataPesananTidakValidException("Harga dasar harus lebih dari 0!");
        }
            
        this.namaKopi = "Kopi Regular";
        this.hargaDasar = hargaDasar;
        this.pelanggan = pelanggan;
    }
    
    abstract public int hitungTotalHarga();
}
