package entity;

public class Admin extends User {

    public Admin() {
    }

    public Admin(int id, String username, String password) {
        super(id, username, password);
    }

    @Override
    public void login() {
        System.out.println("Admin berhasil login");
    }
}