package SystemLaundryMVCModel;

import java.math.BigDecimal;

public class Layanan {
    private final int id;
    private final String nama;
    private final BigDecimal harga;
    public Layanan(int id, String nama, BigDecimal harga) { this.id=id; this.nama=nama; this.harga=harga; }
    public int getId() { return id; }
    public String getNama() { return nama; }
    public BigDecimal getHarga() { return harga; }
    @Override public String toString() { return nama + "  •  Rp " + harga.stripTrailingZeros().toPlainString() + "/kg"; }
}
