package SystemLaundryMVCModel;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Transaksi {
    private final int id, idPelanggan, idLayanan;
    private final LocalDate tanggal;
    private final BigDecimal berat, hargaPerKg;
    private final String status;
    public Transaksi(int id, int idPelanggan, int idLayanan, LocalDate tanggal, BigDecimal berat, BigDecimal hargaPerKg, String status) {
        this.id=id; this.idPelanggan=idPelanggan; this.idLayanan=idLayanan; this.tanggal=tanggal; this.berat=berat; this.hargaPerKg=hargaPerKg; this.status=status;
    }
    public int getId(){return id;} public int getIdPelanggan(){return idPelanggan;} public int getIdLayanan(){return idLayanan;}
    public LocalDate getTanggal(){return tanggal;} public BigDecimal getBerat(){return berat;} public BigDecimal getHargaPerKg(){return hargaPerKg;}
    public String getStatus(){return status;} public BigDecimal getTotal(){return berat.multiply(hargaPerKg);}
}
