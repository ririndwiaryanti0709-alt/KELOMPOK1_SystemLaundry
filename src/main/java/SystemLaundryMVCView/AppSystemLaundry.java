package SystemLaundryMVCView;

import SystemLaundryMVCController.SystemLaundryController;
import SystemLaundryMVCModel.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Tampilan desktop klasik untuk Sistem Informasi Laundry.
 * Seluruh proses database dan CRUD tetap ditangani Controller dan DAO.
 */
public class AppSystemLaundry extends JFrame {
    // Tema biru klasik Java Swing
    private static final Color BIRU = new Color(48, 104, 157);
    private static final Color BIRU_TUA = new Color(35, 78, 119);
    private static final Color BIRU_MUDA = new Color(220, 233, 245);
    private static final Color LATAR = new Color(238, 242, 246);
    private static final Color GARIS = new Color(170, 185, 200);

    private final SystemLaundryController controller = new SystemLaundryController();
    private final JTable tabelPelanggan = new JTable();
    private final JTable tabelTransaksi = new JTable();

    private final JTextField nama = new JTextField();
    private final JTextField telp = new JTextField();
    private final JTextField tanggal = new JTextField(LocalDate.now().toString());
    private final JTextField berat = new JTextField();
    private final JTextArea alamat = new JTextArea(3, 20);

    private final JComboBox<PelangganItem> pilihPelanggan = new JComboBox<>();
    private final JComboBox<Layanan> pilihLayanan = new JComboBox<>();
    private final JComboBox<String> status = new JComboBox<>(
            new String[]{"Diproses", "Dicuci", "Siap Diambil", "Selesai"});

    private int editPelanggan = -1;
    private int editTransaksi = -1;
    private List<Pelanggan> dataPelanggan = new ArrayList<>();
    private List<Transaksi> dataTransaksi = new ArrayList<>();

    public AppSystemLaundry() {
        setTitle("Sistem Informasi Laundry");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 720);
        setMinimumSize(new Dimension(850, 620));
        setLocationRelativeTo(null);
        getContentPane().setBackground(LATAR);
        setLayout(new BorderLayout());

        add(header(), BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Dialog", Font.PLAIN, 13));
        tabs.addTab("Data Pelanggan", customerPanel());
        tabs.addTab("Transaksi Laundry", transactionPanel());
        add(tabs, BorderLayout.CENTER);

        refreshAll();
    }

    private JPanel header() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BIRU);
        panel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel title = new JLabel("SISTEM INFORMASI LAUNDRY");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Dialog", Font.BOLD, 22));
        panel.add(title, BorderLayout.WEST);

        JLabel subtitle = new JLabel("Pengelolaan Data Pelanggan dan Transaksi");
        subtitle.setForeground(Color.WHITE);
        subtitle.setFont(new Font("Dialog", Font.PLAIN, 12));
        panel.add(subtitle, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel customerPanel() {
        JPanel page = pagePanel();
        JPanel form = titledPanel("Form Data Pelanggan");
        form.setLayout(new BorderLayout(8, 8));

        alamat.setLineWrap(true);
        alamat.setWrapStyleWord(true);
        JScrollPane alamatScroll = new JScrollPane(alamat);
        alamatScroll.setPreferredSize(new Dimension(300, 58));

        JPanel fields = new JPanel(new GridBagLayout());
        fields.setBackground(Color.WHITE);
        addField(fields, 0, "Nama Pelanggan:", nama);
        addField(fields, 1, "Alamat:", alamatScroll);
        addField(fields, 2, "Nomor Telepon:", telp);
        form.add(fields, BorderLayout.CENTER);

        JButton tambah = makeButton("Tambah / Simpan");
        JButton ubah = makeButton("Ubah");
        JButton hapus = makeButton("Hapus");
        JButton bersihkan = makeButton("Bersihkan");
        JPanel buttons = buttonPanel(tambah, ubah, hapus, bersihkan);
        form.add(buttons, BorderLayout.SOUTH);

        tambah.addActionListener(e -> runAction(() -> {
            controller.simpanPelanggan(editPelanggan, nama.getText(), alamat.getText(),
                    telp.getText(), editPelanggan != -1);
            resetCustomer();
            refreshAll();
            info("Data pelanggan berhasil disimpan.");
        }));
        ubah.addActionListener(e -> loadCustomer());
        hapus.addActionListener(e -> deleteCustomer());
        bersihkan.addActionListener(e -> resetCustomer());

        JPanel tablePanel = titledPanel("Daftar Data Pelanggan");
        tablePanel.setLayout(new BorderLayout(5, 5));
        styleTable(tabelPelanggan);
        tablePanel.add(new JScrollPane(tabelPelanggan), BorderLayout.CENTER);

        page.add(form, BorderLayout.NORTH);
        page.add(tablePanel, BorderLayout.CENTER);
        return page;
    }

    private JPanel transactionPanel() {
        JPanel page = pagePanel();
        JPanel form = titledPanel("Form Transaksi Laundry");
        form.setLayout(new BorderLayout(8, 8));

        JPanel fields = new JPanel(new GridBagLayout());
        fields.setBackground(Color.WHITE);
        addField(fields, 0, "Pelanggan:", pilihPelanggan);
        addField(fields, 1, "Jenis Layanan:", pilihLayanan);
        addField(fields, 2, "Tanggal (YYYY-MM-DD):", tanggal);
        addField(fields, 3, "Status Cucian:", status);
        addField(fields, 4, "Berat (kg):", berat);
        form.add(fields, BorderLayout.CENTER);

        JButton tambah = makeButton("Tambah / Simpan");
        JButton ubah = makeButton("Ubah");
        JButton hapus = makeButton("Hapus");
        JButton bersihkan = makeButton("Bersihkan");
        form.add(buttonPanel(tambah, ubah, hapus, bersihkan), BorderLayout.SOUTH);

        tambah.addActionListener(e -> runAction(() -> {
            PelangganItem pi = (PelangganItem) pilihPelanggan.getSelectedItem();
            controller.simpanTransaksi(editTransaksi, pi == null ? -1 : pi.id,
                    (Layanan) pilihLayanan.getSelectedItem(), tanggal.getText(), berat.getText(),
                    (String) status.getSelectedItem(), editTransaksi != -1);
            resetTransaction();
            refreshAll();
            info("Transaksi berhasil disimpan.");
        }));
        ubah.addActionListener(e -> loadTransaction());
        hapus.addActionListener(e -> deleteTransaction());
        bersihkan.addActionListener(e -> resetTransaction());

        JPanel tablePanel = titledPanel("Riwayat Transaksi");
        tablePanel.setLayout(new BorderLayout(5, 5));
        styleTable(tabelTransaksi);
        tablePanel.add(new JScrollPane(tabelTransaksi), BorderLayout.CENTER);

        page.add(form, BorderLayout.NORTH);
        page.add(tablePanel, BorderLayout.CENTER);
        return page;
    }

    private JPanel pagePanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 10));
        panel.setBackground(LATAR);
        panel.setBorder(new EmptyBorder(12, 14, 12, 14));
        return panel;
    }

    private JPanel titledPanel(String title) {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder(
                new LineBorder(GARIS), title,
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Dialog", Font.BOLD, 13), BIRU_TUA));
        return panel;
    }

    // Setiap label dan input berada dalam baris tersendiri agar tidak bertumpuk/tertukar.
    private void addField(JPanel panel, int row, String label, Component input) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = row;
        c.insets = new Insets(5, 8, 5, 8);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;

        c.gridx = 0;
        c.weightx = 0;
        JLabel text = new JLabel(label);
        text.setFont(new Font("Dialog", Font.PLAIN, 12));
        text.setPreferredSize(new Dimension(175, 27));
        panel.add(text, c);

        c.gridx = 1;
        c.weightx = 1;
        input.setFont(new Font("Dialog", Font.PLAIN, 12));
        input.setPreferredSize(new Dimension(350, input instanceof JScrollPane ? 58 : 28));
        panel.add(input, c);
    }

    private JPanel buttonPanel(JButton... buttons) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 7, 5));
        panel.setBackground(Color.WHITE);
        for (JButton button : buttons) panel.add(button);
        return panel;
    }

    // Tombol tetap memakai bentuk standar Swing, hanya diberi warna biru muda.
    private JButton makeButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Dialog", Font.PLAIN, 12));
        button.setBackground(BIRU_MUDA);
        button.setForeground(BIRU_TUA);
        button.setFocusPainted(true);
        button.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(125, 153, 180)),
                new EmptyBorder(5, 12, 5, 12)));
        return button;
    }

    private void styleTable(JTable table) {
        table.setRowHeight(25);
        table.setFont(new Font("Dialog", Font.PLAIN, 12));
        table.setGridColor(new Color(205, 215, 225));
        table.setSelectionBackground(BIRU_MUDA);
        table.setSelectionForeground(Color.BLACK);
        table.setFillsViewportHeight(true);
        table.setAutoCreateRowSorter(true);
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Dialog", Font.BOLD, 12));
        header.setBackground(BIRU_MUDA);
        header.setForeground(BIRU_TUA);
        header.setPreferredSize(new Dimension(0, 27));
    }

    private DefaultTableModel tableModel(String[] columns) {
        return new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
    }

    private void refreshAll() {
        try {
            dataPelanggan = controller.getPelanggan();
            tabelPelanggan.setModel(tableModel(
                    new String[]{"ID", "Nama Pelanggan", "Alamat", "Nomor Telepon"}));
            DefaultTableModel pm = (DefaultTableModel) tabelPelanggan.getModel();
            for (Pelanggan p : dataPelanggan) {
                pm.addRow(new Object[]{p.getId(), p.getNama(), p.getAlamat(), p.getNoTelp()});
            }

            pilihPelanggan.removeAllItems();
            for (Pelanggan p : dataPelanggan) {
                pilihPelanggan.addItem(new PelangganItem(p.getId(), p.getNama()));
            }

            pilihLayanan.removeAllItems();
            for (Layanan l : controller.getLayanan()) pilihLayanan.addItem(l);

            dataTransaksi = controller.getTransaksi();
            tabelTransaksi.setModel(tableModel(
                    new String[]{"ID", "Pelanggan", "Layanan", "Tanggal", "Berat (kg)", "Total (Rp)", "Status"}));
            DefaultTableModel tm = (DefaultTableModel) tabelTransaksi.getModel();
            for (Object[] row : controller.getTransaksiJoin()) tm.addRow(row);
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void loadCustomer() {
        int row = tabelPelanggan.getSelectedRow();
        if (row < 0) { info("Pilih baris pelanggan pada tabel terlebih dahulu."); return; }
        Pelanggan p = dataPelanggan.get(tabelPelanggan.convertRowIndexToModel(row));
        editPelanggan = p.getId();
        nama.setText(p.getNama());
        alamat.setText(p.getAlamat());
        telp.setText(p.getNoTelp());
    }

    private void deleteCustomer() {
        int row = tabelPelanggan.getSelectedRow();
        if (row < 0) { info("Pilih pelanggan yang ingin dihapus."); return; }
        Pelanggan p = dataPelanggan.get(tabelPelanggan.convertRowIndexToModel(row));
        if (JOptionPane.showConfirmDialog(this, "Hapus pelanggan " + p.getNama() + "?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            runAction(() -> {
                controller.hapusPelanggan(p.getId());
                resetCustomer();
                refreshAll();
                info("Pelanggan berhasil dihapus.");
            });
        }
    }

    private void loadTransaction() {
        int row = tabelTransaksi.getSelectedRow();
        if (row < 0) { info("Pilih baris transaksi pada tabel terlebih dahulu."); return; }
        int id = (Integer) tabelTransaksi.getValueAt(tabelTransaksi.convertRowIndexToModel(row), 0);
        Transaksi t = dataTransaksi.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
        if (t == null) return;
        editTransaksi = id;
        for (int i = 0; i < pilihPelanggan.getItemCount(); i++) {
            if (pilihPelanggan.getItemAt(i).id == t.getIdPelanggan()) pilihPelanggan.setSelectedIndex(i);
        }
        for (int i = 0; i < pilihLayanan.getItemCount(); i++) {
            if (pilihLayanan.getItemAt(i).getId() == t.getIdLayanan()) pilihLayanan.setSelectedIndex(i);
        }
        tanggal.setText(t.getTanggal().toString());
        berat.setText(t.getBerat().toPlainString());
        status.setSelectedItem(t.getStatus());
    }

    private void deleteTransaction() {
        int row = tabelTransaksi.getSelectedRow();
        if (row < 0) { info("Pilih transaksi yang ingin dihapus."); return; }
        int id = (Integer) tabelTransaksi.getValueAt(tabelTransaksi.convertRowIndexToModel(row), 0);
        if (JOptionPane.showConfirmDialog(this, "Hapus transaksi #" + id + "?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            runAction(() -> {
                controller.hapusTransaksi(id);
                resetTransaction();
                refreshAll();
                info("Transaksi berhasil dihapus.");
            });
        }
    }

    private void resetCustomer() {
        editPelanggan = -1;
        nama.setText("");
        alamat.setText("");
        telp.setText("");
        tabelPelanggan.clearSelection();
    }

    private void resetTransaction() {
        editTransaksi = -1;
        tanggal.setText(LocalDate.now().toString());
        berat.setText("");
        status.setSelectedIndex(0);
        tabelTransaksi.clearSelection();
    }

    private void runAction(Work work) {
        try { work.run(); } catch (Exception ex) { showError(ex); }
    }

    private void showError(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Terjadi Kesalahan", JOptionPane.ERROR_MESSAGE);
    }

    private void info(String message) {
        JOptionPane.showMessageDialog(this, message, "Sistem Informasi Laundry", JOptionPane.INFORMATION_MESSAGE);
    }

    private interface Work { void run() throws Exception; }

    private static class PelangganItem {
        final int id;
        final String nama;
        PelangganItem(int id, String nama) { this.id = id; this.nama = nama; }
        @Override public String toString() { return nama + " (#" + id + ")"; }
    }
}
