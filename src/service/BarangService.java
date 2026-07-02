package service;

import entity.Barang;
import repository.BarangRepository;

import java.util.List;

public class BarangService {

    private BarangRepository repository = new BarangRepository();

    public void tambahBarang(Barang barang) {
        if (barang.getNamaBarang().isEmpty()) {
            throw new IllegalArgumentException("Nama barang tidak boleh kosong");
        }

        repository.insert(barang);
    }

    public void ubahBarang(Barang barang) {
        repository.update(barang);
    }

    public void hapusBarang(int id) {
        repository.delete(id);
    }

    public Barang cariBarang(int id) {
        return repository.findById(id);
    }

    public List<Barang> tampilSemuaBarang() {
        return repository.findAll();
    }
}