import java.util.Scanner;

public class SwalayanaMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Membuat beberapa pelanggan contoh
        Swalayan pelanggan1 = new Swalayan("Dikaa", "3890", 5000, "1234");
        Swalayan pelanggan2 = new Swalayan("Asep Tambal Ban", "5690", 1000000, "5678");
        Swalayan pelanggan3 = new Swalayan("Dimas Rumah Makan", "7490", 2000000, "9012");

        boolean keluar = false;

        while (!keluar) {
            System.out.println("\n====== SISTEM TRANSAKSI SWALAYAN TINY ======");
            System.out.println("1. Lihat Informasi Pelanggan");
            System.out.println("2. Pembelian");
            System.out.println("3. Top Up Saldo");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu (1-4): ");

            int pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Pilih pelanggan (1.Dikaa, 2.Asep Tambal Ban, 3.Dimas Rumah Makan): ");
                    int pilihPelanggan = scanner.nextInt();
                    scanner.nextLine();
                    
                    Swalayan pelangganAktif = null;
                    switch (pilihPelanggan) {
                        case 1:
                            pelangganAktif = pelanggan1;
                            break;
                        case 2:
                            pelangganAktif = pelanggan2;
                            break;
                        case 3:
                            pelangganAktif = pelanggan3;
                            break;
                        default:
                            System.out.println("Pilihan tidak valid!");
                    }

                    if (pelangganAktif != null) {
                        pelangganAktif.tampilkanInformasi();
                    }
                    break;

                case 2:
                    System.out.print("Pilih pelanggan (1.Dikaa, 2.Asep Tambal Ban, 3.Dimas Rumah Makan): ");
                    pilihPelanggan = scanner.nextInt();
                    scanner.nextLine();

                    Swalayan pelangganAktif2 = null;
                    switch (pilihPelanggan) {
                        case 1:
                            pelangganAktif2 = pelanggan1;
                            break;
                        case 2:
                            pelangganAktif2 = pelanggan2;
                            break;
                        case 3:
                            pelangganAktif2 = pelanggan3;
                            break;
                        default:
                            System.out.println("Pilihan tidak valid!");
                    }

                    if (pelangganAktif2 != null) {
                        System.out.print("Masukkan nomor pelanggan: ");
                        String nomorInput = scanner.nextLine();
                        System.out.print("Masukkan PIN: ");
                        String pinInput = scanner.nextLine();
                        System.out.print("Masukkan jumlah pembelian (Rp): ");
                        double jumlahPembelian = scanner.nextDouble();
                        scanner.nextLine();

                        pelangganAktif2.pembelian(jumlahPembelian, nomorInput, pinInput);
                    }
                    break;

                case 3:
                    System.out.print("Pilih pelanggan (1.Dikaa, 2.Asep Tambal Ban, 3.Dimas Rumah Makan): ");
                    pilihPelanggan = scanner.nextInt();
                    scanner.nextLine();

                    Swalayan pelangganAktif3 = null;
                    switch (pilihPelanggan) {
                        case 1:
                            pelangganAktif3 = pelanggan1;
                            break;
                        case 2:
                            pelangganAktif3 = pelanggan2;
                            break;
                        case 3:
                            pelangganAktif3 = pelanggan3;
                            break;
                        default:
                            System.out.println("Pilihan tidak valid!");
                    }

                    if (pelangganAktif3 != null) {
                        System.out.print("Masukkan nomor pelanggan: ");
                        String nomorInput = scanner.nextLine();
                        System.out.print("Masukkan PIN: ");
                        String pinInput = scanner.nextLine();
                        System.out.print("Masukkan jumlah top up (Rp): ");
                        double jumlahTopUp = scanner.nextDouble();
                        scanner.nextLine();

                        pelangganAktif3.topUp(jumlahTopUp, nomorInput, pinInput);
                    }
                    break;

                case 4:
                    System.out.println("Terima kasih! Sampai jumpa.");
                    keluar = true;
                    break;

                default:
                    System.out.println("Pilihan tidak valid! Silakan coba lagi.");
            }
        }

        scanner.close();
    }
}
