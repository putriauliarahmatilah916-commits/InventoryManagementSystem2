package view;

import controller.BarangController;
import entity.Barang;

import javax.swing.*;
import java.util.List;

public class BarangKeluarFrame extends JFrame {

    private JComboBox<String> comboBarang;
    private JTextField txtJumlah;
    private JButton btnProses;

    private BarangController controller = new BarangController();
    private List<Barang> listBarang;

    public BarangKeluarFrame() {
        setTitle("Barang Keluar");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblBarang = new JLabel("Pilih Barang");
        lblBarang.setBounds(20, 20, 100, 25);
        add(lblBarang);

        comboBarang = new JComboBox<>();
        comboBarang.setBounds(120, 20, 200, 25);
        add(comboBarang);

        JLabel lblJumlah = new JLabel("Jumlah");
        lblJumlah.setBounds(20, 60, 100, 25);
        add(lblJumlah);

        txtJumlah = new JTextField();
        txtJumlah.setBounds(120, 60, 200, 25);
        add(txtJumlah);

        btnProses = new JButton("Proses Keluar");
        btnProses.setBounds(120, 100, 150, 30);
        add(btnProses);

        loadBarang();

        btnProses.addActionListener(e -> prosesKeluar());
    }

    private void loadBarang() {
        comboBarang.removeAllItems();

        listBarang = controller.getSemuaBarang();

        for (Barang b : listBarang) {
            comboBarang.addItem(b.getIdBarang() + " - " + b.getNamaBarang());
        }
    }

    private void prosesKeluar() {
        try {
            int index = comboBarang.getSelectedIndex();
            Barang barang = listBarang.get(index);

            int jumlah = Integer.parseInt(txtJumlah.getText());

            if (jumlah > barang.getStok()) {
                JOptionPane.showMessageDialog(this, "Stok tidak cukup");
                return;
            }

            barang.setStok(barang.getStok() - jumlah);

            controller.ubahBarang(barang);

            JOptionPane.showMessageDialog(this, "Barang berhasil keluar");

            loadBarang();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}