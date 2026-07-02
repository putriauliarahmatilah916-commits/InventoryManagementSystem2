package service;

import entity.Supplier;
import repository.SupplierRepository;

import java.util.List;

public class SupplierService {

    private SupplierRepository repository = new SupplierRepository();

    public Supplier cariSupplier(int id) {
        return repository.findById(id);
    }

    public List<Supplier> tampilSemuaSupplier() {
        return repository.findAll();
    }

    public void tambah(Supplier s) {
        repository.insert(s);
    }

    public void update(Supplier s) {
        repository.update(s);
    }

    public void delete(int id) {
        repository.delete(id);
    }
}