import java.util.Scanner;
public class MainKRS03 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AntrianKRS03 antrian = new AntrianKRS03(10);

        int pilih;

        do {
            System.out.println("\n=== MENU ANTRIAN KRS ===");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Proses KRS (2 Mahasiswa)");
            System.out.println("3. Tampilkan Antrian Terdepan");
            System.out.println("4. Tampilkan Semua Antrian");
            System.out.println("5. Tampilkan 2 Antrian Terdepan");
            System.out.println("6. Tampilkan Antrian Paling Belakang");
            System.out.println("7. Jumlah Antrian");
            System.out.println("8. Jumlah Diproses");
            System.out.println("9. Sisa Belum Diproses");
            System.out.println("10. Kosongkan Antrian");
            System.out.println("11. Keluar");
            System.out.print("Pilih: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("NIM   : ");
                    String nim = sc.nextLine();
                    System.out.print("Nama  : ");
                    String nama = sc.nextLine();
                    System.out.print("Prodi : ");
                    String prodi = sc.nextLine();
                    System.out.print("Kelas : ");
                    String kelas = sc.nextLine();

                    Mahasiswa03 mhs = new Mahasiswa03(nim, nama, prodi, kelas);
                    antrian.tambahAntrian(mhs);
                    break;

                case 2:
                    antrian.prosesAntrian();
                    break;

                case 3:
                    antrian.tampilDepan();
                    break;

                case 4:
                    antrian.tampilSemua();
                    break;

                case 5:
                    antrian.tampil2Depan();
                    break;

                case 6:
                    antrian.tampilAkhir();
                    break;

                case 7:
                    System.out.println("Jumlah antrian: " + antrian.getJumlahAntrian());
                    break;

                case 8:
                    System.out.println("Jumlah diproses: " + antrian.getJumlahDiproses());
                    break;

                case 9:
                    System.out.println("Sisa belum diproses: " + antrian.getSisaBelumDiproses());
                    break;

                case 10:
                    antrian.Clear();
                    break;
            }

        } while (pilih != 11);
    }
}