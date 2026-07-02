package controller;

import entity.Supplier;
import service.SupplierService;

import java.util.List;

public class SupplierController {

    private SupplierService service = new SupplierService();

    // INSERT (dipakai tombol Simpan)
    public void insert(String nama, String alamat, String telepon) {
        Supplier s = new Supplier();
        s.setNama(nama);
        s.setAlamat(alamat);
        s.setTelepon(telepon);

        service.tambah(s);
    }

    // UPDATE (dipakai tombol Update)
    public void update(int id, String nama, String alamat, String telepon) {
        Supplier s = new Supplier();
        s.setIdSupplier(id);
        s.setNama(nama);
        s.setAlamat(alamat);
        s.setTelepon(telepon);

        service.update(s);
    }

    // DELETE (dipakai tombol Hapus)
    public void delete(int id) {
        service.delete(id);
    }

    // LOAD DATA (dipakai loadData() di Frame)
    public List<Supplier> getAll() {
        return service.tampilSemuaSupplier();
    }
}