package controller;

import entity.Barang;
import service.BarangService;

import java.util.List;

public class BarangController {

    private BarangService service = new BarangService();

    public void tambahBarang(Barang barang) {
        service.tambahBarang(barang);
    }

    public void ubahBarang(Barang barang) {
        service.ubahBarang(barang);
    }

    public void hapusBarang(int id) {
        service.hapusBarang(id);
    }

    public Barang cariBarang(int id) {
        return service.cariBarang(id);
    }

    public List<Barang> getSemuaBarang() {
        return service.tampilSemuaBarang();
    }
}