package view;

import controller.BarangController;
import entity.Barang;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class BarangFrame extends JFrame {

    private JTextField txtNama, txtHarga, txtStok;
    private JButton btnTambah, btnHapus, btnRefresh;

    private JTable table;
    private DefaultTableModel model;

    private BarangController controller = new BarangController();

    public BarangFrame() {
        setTitle("Data Barang");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblNama = new JLabel("Nama Barang");
        lblNama.setBounds(20, 20, 100, 25);
        add(lblNama);

        txtNama = new JTextField();
        txtNama.setBounds(120, 20, 150, 25);
        add(txtNama);

        JLabel lblHarga = new JLabel("Harga");
        lblHarga.setBounds(20, 50, 100, 25);
        add(lblHarga);

        txtHarga = new JTextField();
        txtHarga.setBounds(120, 50, 150, 25);
        add(txtHarga);

        JLabel lblStok = new JLabel("Stok");
        lblStok.setBounds(20, 80, 100, 25);
        add(lblStok);

        txtStok = new JTextField();
        txtStok.setBounds(120, 80, 150, 25);
        add(txtStok);

        btnTambah = new JButton("Tambah");
        btnTambah.setBounds(300, 20, 100, 25);
        add(btnTambah);

        btnHapus = new JButton("Hapus");
        btnHapus.setBounds(300, 50, 100, 25);
        add(btnHapus);

        btnRefresh = new JButton("Refresh");
        btnRefresh.setBounds(300, 80, 100, 25);
        add(btnRefresh);

        table = new JTable();
        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Nama");
        model.addColumn("Harga");
        model.addColumn("Stok");

        table.setModel(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 130, 540, 200);
        add(scrollPane);

        btnTambah.addActionListener(e -> tambahBarang());
        btnHapus.addActionListener(e -> hapusBarang());
        btnRefresh.addActionListener(e -> loadData());

        loadData();
    }

    private void tambahBarang() {
        try {
            Barang barang = new Barang();
            barang.setNamaBarang(txtNama.getText());
            barang.setHarga(Integer.parseInt(txtHarga.getText()));
            barang.setStok(Integer.parseInt(txtStok.getText()));

            controller.tambahBarang(barang);

            JOptionPane.showMessageDialog(this, "Berhasil ditambah");
            loadData();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void hapusBarang() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data dulu");
            return;
        }

        int id = Integer.parseInt(table.getValueAt(row, 0).toString());
        controller.hapusBarang(id);

        JOptionPane.showMessageDialog(this, "Berhasil dihapus");
        loadData();
    }

    private void loadData() {
        model.setRowCount(0);

        List<Barang> list = controller.getSemuaBarang();

        for (Barang b : list) {
            model.addRow(new Object[]{
                    b.getIdBarang(),
                    b.getNamaBarang(),
                    b.getHarga(),
                    b.getStok()
            });
        }
    }
}