package entity;

public class Supplier {

    private int idSupplier;
    private String nama;
    private String alamat;
    private String telepon;

    public Supplier() {
    }

    public Supplier(int idSupplier, String nama, String alamat, String telepon) {
        this.idSupplier = idSupplier;
        this.nama = nama;
        this.alamat = alamat;
        this.telepon = telepon;
    }

    public int getIdSupplier() {
        return idSupplier;
    }

    public void setIdSupplier(int idSupplier) {
        this.idSupplier = idSupplier;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getTelepon() {
        return telepon;
    }

    public void setTelepon(String telepon) {
        this.telepon = telepon;
    }
}