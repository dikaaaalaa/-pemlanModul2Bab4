public class Swalayan {
    private String nama;
    private final String nomorPelanggan;
    private double saldo;
    private String pin;
    private int kesalahanAutentikasi;
    private boolean terblokir;
    private static final double SALDO_MINIMAL = 10000;

    public Swalayan(String nama, String nomorPelanggan, double saldo, String pin) {
        this.nama = nama;
        this.nomorPelanggan = nomorPelanggan;
        this.saldo = saldo;
        this.pin = pin;
        this.kesalahanAutentikasi = 0;
        this.terblokir = false;
    }

    public String getNama() {
        return nama;
    }

    public String getNomorPelanggan() {
        return nomorPelanggan;
    }

    public double getSaldo() {
        return saldo;
    }

    public boolean isTerblokir() {
        return terblokir;
    }

    // Validasi PIN dan nomor pelanggan
    public boolean autentikasi(String nomorInput, String pinInput) {
        if (terblokir) {
            System.out.println("Akun Anda telah diblokir!");
            return false;
        }

        if (nomorInput.equals(nomorPelanggan) && pinInput.equals(pin)) {
            kesalahanAutentikasi = 0;
            return true;
        } else {
            kesalahanAutentikasi++;
            System.out.println("Autentikasi gagal. Percobaan ke-" + kesalahanAutentikasi);
            
            if (kesalahanAutentikasi >= 3) {
                terblokir = true;
                System.out.println("Akun Anda telah diblokir karena 3x kesalahan autentikasi!");
            }
            return false;
        }
    }

    // Menentukan jenis pelanggan berdasarkan 2 digit pertama nomor pelanggan
    private String getJenisPelanggan() {
        String duaDigitAwal = nomorPelanggan.substring(0, 2);
        switch (duaDigitAwal) {
            case "38":
                return "Silver";
            case "56":
                return "Gold";
            case "74":
                return "Platinum";
            default:
                return "Tidak diketahui";
        }
    }

    // Menghitung cashback berdasarkan jenis pelanggan dan jumlah pembelian
    private double hitungCashback(double jumlahPembelian) {
        String jenisPelanggan = getJenisPelanggan();
        double cashback = 0;

        switch (jenisPelanggan) {
            case "Silver":
                if (jumlahPembelian > 1000000) {
                    cashback = jumlahPembelian * 0.05;
                }
                break;
            case "Gold":
                if (jumlahPembelian > 1000000) {
                    cashback = jumlahPembelian * 0.07;
                } else {
                    cashback = jumlahPembelian * 0.02;
                }
                break;
            case "Platinum":
                if (jumlahPembelian > 1000000) {
                    cashback = jumlahPembelian * 0.10;
                } else {
                    cashback = jumlahPembelian * 0.05;
                }
                break;
        }

        return cashback;
    }
