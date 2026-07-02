package view;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class DashboardFrame extends JFrame {

    private JButton btnSupplier;

    public DashboardFrame() {
        setTitle("Dashboard");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        btnSupplier = new JButton("Supplier");
        btnSupplier.setBounds(80, 60, 120, 30);

        add(btnSupplier);

        btnSupplier.addActionListener((ActionEvent e) -> {
            new SupplierFrame().setVisible(true);
        });
    }
}