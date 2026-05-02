public class Main {
    public static void main(String[] args) {
        // Buat akun baru
        BankAccount akun1 = new BankAccount("123456789", "Purnama");

        // Coba deposit positif
        akun1.deposit(500.0);

        // Coba deposit negatif
        akun1.deposit(-100.0);

        // Coba tarik tunai melebihi saldo
        akun1.withdraw(1000.0);

        // Coba tarik tunai valid
        akun1.withdraw(200.0);

        // Print saldo akhir
        System.out.println("Saldo akhir: " + akun1.getBalance());
    }
}
