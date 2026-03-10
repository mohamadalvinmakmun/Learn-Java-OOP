package programmer.zaman.now.application;

public class DatabaseApp {

    static void main(String[] args) {
        connectDatabase("eko", null);
    }

    static void connectDatabase(String username, String password){
        if (username == null || password == null)
        System.out.println("Tidak bisa koneksi ke database");
    }
}