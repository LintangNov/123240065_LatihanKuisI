
package latkuis;


public class Pelanggan {
    private String idPelanggan;
    private String nama;
    private int noMeja;

    public static int idCount = 1;

    public Pelanggan(String nama, int noMeja) {
        
        this.idPelanggan = String.format("C%03d", idCount);
        idCount++;
        this.noMeja = noMeja;
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }
    
    public String getIdPelanggan() {
        return idPelanggan;
    }

    public void setIdPelanggan(String idPelanggan) {
        this.idPelanggan = idPelanggan;
    }

    public int getNoMeja() {
        return noMeja;
    }

    public void setNoMeja(int noMeja) {
        this.noMeja = noMeja;
    }
    
}
