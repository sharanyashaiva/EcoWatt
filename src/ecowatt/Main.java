package ecowatt;

public class Main {
    public static void main(String[] args) {
        DatabaseManager.createTable();
        new Dashboard();
    }
}