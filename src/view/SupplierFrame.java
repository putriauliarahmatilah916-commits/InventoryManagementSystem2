package view;

import controller.SupplierController;
import entity.Supplier;

import javax.swing.*;
import java.util.List;

public class SupplierFrame extends JFrame {

    private JTextField txtNama;
    private JTextField txtAlamat;
    private JTextField txtTelepon;

    private JButton btnSimpan;
    private JButton btnUpdate;
    private JButton btnHapus;

    private JTextArea areaData;

    private SupplierController controller = new SupplierController();

    public SupplierFrame() {
        setTitle("Supplier");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // INPUT
        JLabel lblNama = new JLabel("Nama");
        lblNama.setBounds(20, 20, 100, 25);
        add(lblNama);

        txtNama = new JTextField();
        txtNama.setBounds(120, 20, 200, 25);
        add(txtNama);

        JLabel lblAlamat = new JLabel("Alamat");
        lblAlamat.setBounds(20, 60, 100, 25);
        add(lblAlamat);

        txtAlamat = new JTextField();
        txtAlamat.setBounds(120, 60, 200, 25);
        add(txtAlamat);

        JLabel lblTelepon = new JLabel("Telepon");
        lblTelepon.setBounds(20, 100, 100, 25);
        add(lblTelepon);

        txtTelepon = new JTextField();
        txtTelepon.setBounds(120, 100, 200, 25);
        add(txtTelepon);

        // BUTTON
        btnSimpan = new JButton("Simpan");
        btnSimpan.setBounds(20, 140, 100, 30);
        add(btnSimpan);

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(130, 140, 100, 30);
        add(btnUpdate);

        btnHapus = new JButton("Hapus");
        btnHapus.setBounds(240, 140, 100, 30);
        add(btnHapus);

        // AREA
        areaData = new JTextArea();
        JScrollPane scroll = new JScrollPane(areaData);
        scroll.setBounds(20, 190, 440, 150);
        add(scroll);

        // ACTION
        btnSimpan.addActionListener(e -> {
            controller.insert(
                    txtNama.getText(),
                    txtAlamat.getText(),
                    txtTelepon.getText()
            );
            loadData();
        });

        btnUpdate.addActionListener(e -> {
            String idStr = JOptionPane.showInputDialog("Masukkan ID Supplier:");

            if (idStr != null) {
                int id = Integer.parseInt(idStr);

                controller.update(
                        id,
                        txtNama.getText(),
                        txtAlamat.getText(),
                        txtTelepon.getText()
                );
                loadData();
            }
        });

        btnHapus.addActionListener(e -> {
            String idStr = JOptionPane.showInputDialog("Masukkan ID Supplier:");

            if (idStr != null) {
                int id = Integer.parseInt(idStr);
                controller.delete(id);
                loadData();
            }
        });

        loadData();
    }

    private void loadData() {
        List<Supplier> list = controller.getAll();

        areaData.setText("");

        for (Supplier s : list) {
            areaData.append(
                    s.getIdSupplier() + " | " +
                    s.getNama() + " | " +
                    s.getAlamat() + " | " +
                    s.getTelepon() + "\n"
            );
        }
    }
}