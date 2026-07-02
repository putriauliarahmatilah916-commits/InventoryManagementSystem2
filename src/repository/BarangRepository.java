package repository;

import database.DatabaseConnection;
import entity.Barang;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BarangRepository implements CrudRepository<Barang> {

    private Connection connection;

    public BarangRepository() {
        connection = DatabaseConnection.getConnection();
    }

    @Override
    public void insert(Barang barang) {
        String sql = "INSERT INTO barang(nama_barang, harga, stok, id_supplier) VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, barang.getNamaBarang());
            ps.setDouble(2, barang.getHarga());
            ps.setInt(3, barang.getStok());
            ps.setInt(4, 1); // sementara supplier default

            ps.executeUpdate();
            System.out.println("Barang berhasil ditambahkan.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void update(Barang barang) {
        String sql = "UPDATE barang SET nama_barang=?, harga=?, stok=? WHERE id_barang=?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, barang.getNamaBarang());
            ps.setDouble(2, barang.getHarga());
            ps.setInt(3, barang.getStok());
            ps.setInt(4, barang.getIdBarang());

            ps.executeUpdate();
            System.out.println("Barang berhasil diupdate.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM barang WHERE id_barang=?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Barang berhasil dihapus.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public Barang findById(int id) {

        String sql = "SELECT * FROM barang WHERE id_barang=?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Barang barang = new Barang();

                barang.setIdBarang(rs.getInt("id_barang"));
                barang.setNamaBarang(rs.getString("nama_barang"));
                barang.setHarga(rs.getDouble("harga"));
                barang.setStok(rs.getInt("stok"));

                return barang;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    @Override
    public List<Barang> findAll() {

        List<Barang> list = new ArrayList<>();

        String sql = "SELECT * FROM barang";

        try (Statement st = connection.createStatement()) {

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Barang barang = new Barang();

                barang.setIdBarang(rs.getInt("id_barang"));
                barang.setNamaBarang(rs.getString("nama_barang"));
                barang.setHarga(rs.getDouble("harga"));
                barang.setStok(rs.getInt("stok"));

                list.add(barang);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return list;
    }
}