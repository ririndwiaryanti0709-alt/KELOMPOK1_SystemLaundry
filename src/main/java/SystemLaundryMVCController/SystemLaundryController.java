package SystemLaundryMVCController;

import SystemLaundryMVCModel.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.sql.SQLException;

public class SystemLaundryController {
    private final DAOSystemLaundry dao = new DAOSystemLaundry();
    public List<Pelanggan> getPelanggan() throws SQLException { return dao.getPelanggan(); }
    public List<Layanan> getLayanan() throws SQLException { return dao.getLayanan(); }
    public List<Transaksi> getTransaksi() throws SQLException { return dao.getTransaksi(); }
    public List<Object[]> getTransaksiJoin() throws SQLException { return dao.getTransaksiJoin(); }
    public void simpanPelanggan(int id,String nama,String alamat,String telp,boolean edit) throws Exception {
        wajib(nama,"Nama"); wajib(alamat,"Alamat"); wajib(telp,"Nomor telepon");
        dao.simpanPelanggan(new Pelanggan(id,nama.trim(),alamat.trim(),telp.trim()),edit);
    }
    public void hapusPelanggan(int id) throws SQLException { dao.hapusPelanggan(id); }
    public void simpanTransaksi(int id,int idPelanggan,Layanan layanan,String tanggal,String berat,String status,boolean edit) throws Exception {
        if(idPelanggan<=0)throw new IllegalArgumentException("Pilih pelanggan terlebih dahulu.");
        if(layanan==null)throw new IllegalArgumentException("Pilih layanan terlebih dahulu.");
        LocalDate tgl=LocalDate.parse(tanggal.trim()); BigDecimal kg=new BigDecimal(berat.trim().replace(',','.'));
        if(kg.compareTo(BigDecimal.ZERO)<=0)throw new IllegalArgumentException("Berat harus lebih dari 0 kg.");
        dao.simpanTransaksi(new Transaksi(id,idPelanggan,layanan.getId(),tgl,kg,layanan.getHarga(),status),edit);
    }
    public void hapusTransaksi(int id) throws SQLException { dao.hapusTransaksi(id); }
    private void wajib(String s,String label){if(s==null||s.trim().isEmpty())throw new IllegalArgumentException(label+" wajib diisi.");}
}
