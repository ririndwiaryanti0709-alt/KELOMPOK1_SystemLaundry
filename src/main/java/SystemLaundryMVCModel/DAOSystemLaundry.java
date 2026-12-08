package SystemLaundryMVCModel;

import SystemLaundryMVCConfig.DBConnector;
import java.sql.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class DAOSystemLaundry {
    public List<Pelanggan> getPelanggan() throws SQLException {
        List<Pelanggan> out=new ArrayList<>();
        try(Connection c=DBConnector.getConnection(); PreparedStatement p=c.prepareStatement("SELECT * FROM tb_pelanggan ORDER BY id_pelanggan DESC"); ResultSet r=p.executeQuery()) {
            while(r.next()) out.add(new Pelanggan(r.getInt("id_pelanggan"),r.getString("nama"),r.getString("alamat"),r.getString("no_telp")));
        } return out;
    }
    public void simpanPelanggan(Pelanggan x, boolean edit) throws SQLException {
        String sql=edit?"UPDATE tb_pelanggan SET nama=?,alamat=?,no_telp=? WHERE id_pelanggan=?":"INSERT INTO tb_pelanggan(nama,alamat,no_telp) VALUES(?,?,?)";
        try(Connection c=DBConnector.getConnection(); PreparedStatement p=c.prepareStatement(sql)) {
            p.setString(1,x.getNama()); p.setString(2,x.getAlamat()); p.setString(3,x.getNoTelp()); if(edit)p.setInt(4,x.getId()); p.executeUpdate();
        }
    }
    public void hapusPelanggan(int id) throws SQLException {
        try(Connection c=DBConnector.getConnection(); PreparedStatement p=c.prepareStatement("DELETE FROM tb_pelanggan WHERE id_pelanggan=?")){p.setInt(1,id);p.executeUpdate();}
    }
    public List<Layanan> getLayanan() throws SQLException {
        List<Layanan> out=new ArrayList<>();
        try(Connection c=DBConnector.getConnection(); PreparedStatement p=c.prepareStatement("SELECT * FROM tb_layanan ORDER BY id_layanan"); ResultSet r=p.executeQuery()) {
            while(r.next())out.add(new Layanan(r.getInt("id_layanan"),r.getString("nama_layanan"),r.getBigDecimal("harga_per_kg")));
        } return out;
    }
    public List<Transaksi> getTransaksi() throws SQLException {
        List<Transaksi> out=new ArrayList<>();
        try(Connection c=DBConnector.getConnection(); PreparedStatement p=c.prepareStatement("SELECT * FROM tb_transaksi ORDER BY id_transaksi DESC"); ResultSet r=p.executeQuery()) {
            while(r.next())out.add(new Transaksi(r.getInt("id_transaksi"),r.getInt("id_pelanggan"),r.getInt("id_layanan"),r.getDate("tanggal").toLocalDate(),r.getBigDecimal("berat_kg"),r.getBigDecimal("harga_per_kg"),r.getString("status")));
        } return out;
    }
    public List<Object[]> getTransaksiJoin() throws SQLException {
        List<Object[]> out=new ArrayList<>();
        String sql="SELECT t.id_transaksi,p.nama,l.nama_layanan,t.tanggal,t.berat_kg,(t.berat_kg*t.harga_per_kg) total,t.status FROM tb_transaksi t JOIN tb_pelanggan p ON p.id_pelanggan=t.id_pelanggan JOIN tb_layanan l ON l.id_layanan=t.id_layanan ORDER BY t.id_transaksi DESC";
        try(Connection c=DBConnector.getConnection(); PreparedStatement p=c.prepareStatement(sql); ResultSet r=p.executeQuery()) {
            while(r.next())out.add(new Object[]{r.getInt("id_transaksi"),r.getString("nama"),r.getString("nama_layanan"),r.getDate("tanggal"),r.getBigDecimal("berat_kg"),r.getBigDecimal("total"),r.getString("status")});
        } return out;
    }
    public void simpanTransaksi(Transaksi t, boolean edit) throws SQLException {
        String sql=edit?"UPDATE tb_transaksi SET id_pelanggan=?,id_layanan=?,tanggal=?,berat_kg=?,harga_per_kg=?,status=? WHERE id_transaksi=?":"INSERT INTO tb_transaksi(id_pelanggan,id_layanan,tanggal,berat_kg,harga_per_kg,status) VALUES(?,?,?,?,?,?)";
        try(Connection c=DBConnector.getConnection(); PreparedStatement p=c.prepareStatement(sql)) {
            p.setInt(1,t.getIdPelanggan());p.setInt(2,t.getIdLayanan());p.setDate(3,java.sql.Date.valueOf(t.getTanggal()));p.setBigDecimal(4,t.getBerat());p.setBigDecimal(5,t.getHargaPerKg());p.setString(6,t.getStatus());if(edit)p.setInt(7,t.getId());p.executeUpdate();
        }
    }
    public void hapusTransaksi(int id) throws SQLException {
        try(Connection c=DBConnector.getConnection(); PreparedStatement p=c.prepareStatement("DELETE FROM tb_transaksi WHERE id_transaksi=?")){p.setInt(1,id);p.executeUpdate();}
    }
}
