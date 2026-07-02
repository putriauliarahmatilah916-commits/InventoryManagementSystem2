package repository;

import database.DatabaseConnection;
import entity.Supplier;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SupplierRepository {

    public void insert(Supplier s) {
        String sql = "INSERT INTO supplier (nama, alamat, telepon) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getNama());
            ps.setString(2, s.getAlamat());
            ps.setString(3, s.getTelepon());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(Supplier s) {
        String sql = "UPDATE supplier SET nama=?, alamat=?, telepon=? WHERE id_supplier=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getNama());
            ps.setString(2, s.getAlamat());
            ps.setString(3, s.getTelepon());
            ps.setInt(4, s.getIdSupplier());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM supplier WHERE id_supplier=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Supplier findById(int id) {
        String sql = "SELECT * FROM supplier WHERE id_supplier=?";
        Supplier s = null;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                s = new Supplier();
                s.setIdSupplier(rs.getInt("id_supplier"));
                s.setNama(rs.getString("nama"));
                s.setAlamat(rs.getString("alamat"));
                s.setTelepon(rs.getString("telepon"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return s;
    }

    public List<Supplier> findAll() {
        List<Supplier> list = new ArrayList<>();
        String sql = "SELECT * FROM supplier";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Supplier s = new Supplier();
                s.setIdSupplier(rs.getInt("id_supplier"));
                s.setNama(rs.getString("nama"));
                s.setAlamat(rs.getString("alamat"));
                s.setTelepon(rs.getString("telepon"));
                list.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}