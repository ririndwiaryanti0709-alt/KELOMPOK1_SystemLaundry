package SystemLaundryMVCModel;

public class Pelanggan {
    private final int id;
    private final String nama;
    private final String alamat;
    private final String noTelp;

    public Pelanggan(int id, String nama, String alamat, String noTelp) {
        this.id = id; this.nama = nama; this.alamat = alamat; this.noTelp = noTelp;
    }
    public int getId() { return id; }
    public String getNama() { return nama; }
    public String getAlamat() { return alamat; }
    public String getNoTelp() { return noTelp; }
}
