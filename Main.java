import java.util.Scanner;

/**
 * Indikator 1: Kelas Utama (Main)
 */
public class Main {

    public static void main(String[] args) {
        
        // Indikator 2: Implementasi Array
        Menu[] daftarMenu = new Menu[8];
        daftarMenu[0] = new Menu("Nasi Padang", 25000, "Makanan");
        daftarMenu[1] = new Menu("Ayam Bakar", 30000, "Makanan");
        daftarMenu[2] = new Menu("Gado-Gado", 20000, "Makanan");
        daftarMenu[3] = new Menu("Soto Ayam", 22000, "Makanan");
        daftarMenu[4] = new Menu("Es Teh Manis", 8000, "Minuman");
        daftarMenu[5] = new Menu("Jus Alpukat", 15000, "Minuman");
        daftarMenu[6] = new Menu("Kopi Hitam", 10000, "Minuman");
        daftarMenu[7] = new Menu("Air Mineral", 5000, "Minuman");

        
        tampilkanMenu(daftarMenu);

        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("\n========================================");
        System.out.println("          FORM PEMESANAN (Maks. 4 Item)");
        System.out.println("========================================");
        System.out.println("Masukkan nama menu (Harus sama persis) dan jumlah.");
        System.out.println("Jika tidak ingin memesan 4 item, kosongi nama menu.");

        System.out.print("Pesanan 1 (Nama Menu): ");
        String nama1 = scanner.nextLine();
        System.out.print("Jumlah 1: ");
        int qty1 = scanner.nextInt();
        scanner.nextLine(); 

        System.out.print("Pesanan 2 (Nama Menu): ");
        String nama2 = scanner.nextLine();
        System.out.print("Jumlah 2: ");
        int qty2 = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Pesanan 3 (Nama Menu): ");
        String nama3 = scanner.nextLine();
        System.out.print("Jumlah 3: ");
        int qty3 = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Pesanan 4 (Nama Menu): ");
        String nama4 = scanner.nextLine();
        System.out.print("Jumlah 4: ");
        int qty4 = scanner.nextInt();
        scanner.nextLine();

        scanner.close();

        
        hitungDanCetakStruk(daftarMenu, nama1, qty1, nama2, qty2, nama3, qty3, nama4, qty4);
    }

    
    public static void tampilkanMenu(Menu[] menu) {
        System.out.println("========= MENU RESTORAN =========");
        System.out.println("----------- Makanan -----------");
        System.out.println(menu[0].getNama() + "\t\tRp " + menu[0].getHarga());
        System.out.println(menu[1].getNama() + "\t\tRp " + menu[1].getHarga());
        System.out.println(menu[2].getNama() + "\t\tRp " + menu[2].getHarga());
        System.out.println(menu[3].getNama() + "\t\tRp " + menu[3].getHarga());
        
        System.out.println("----------- Minuman -----------");
        System.out.println(menu[4].getNama() + "\t\tRp " + menu[4].getHarga());
        System.out.println(menu[5].getNama() + "\t\tRp " + menu[5].getHarga());
        System.out.println(menu[6].getNama() + "\t\tRp " + menu[6].getHarga());
        System.out.println(menu[7].getNama() + "\t\tRp " + menu[7].getHarga());
        System.out.println("=================================");
    }

    
    public static int getHargaMenu(Menu[] menu, String namaMenu) {
        
        // Indikator 3: Implementasi struktur keputusan (if-else if)
        if (namaMenu.equalsIgnoreCase(menu[0].getNama())) return menu[0].getHarga();
        else if (namaMenu.equalsIgnoreCase(menu[1].getNama())) return menu[1].getHarga();
        else if (namaMenu.equalsIgnoreCase(menu[2].getNama())) return menu[2].getHarga();
        else if (namaMenu.equalsIgnoreCase(menu[3].getNama())) return menu[3].getHarga();
        else if (namaMenu.equalsIgnoreCase(menu[4].getNama())) return menu[4].getHarga();
        else if (namaMenu.equalsIgnoreCase(menu[5].getNama())) return menu[5].getHarga();
        else if (namaMenu.equalsIgnoreCase(menu[6].getNama())) return menu[6].getHarga();
        else if (namaMenu.equalsIgnoreCase(menu[7].getNama())) return menu[7].getHarga();
        else return 0; 
    }

    
    public static String getKategoriMenu(Menu[] menu, String namaMenu) {
        
        // Indikator 3: Implementasi struktur keputusan (if-else if)
        if (namaMenu.equalsIgnoreCase(menu[0].getNama())) return menu[0].getKategori();
        else if (namaMenu.equalsIgnoreCase(menu[1].getNama())) return menu[1].getKategori();
        else if (namaMenu.equalsIgnoreCase(menu[2].getNama())) return menu[2].getKategori();
        else if (namaMenu.equalsIgnoreCase(menu[3].getNama())) return menu[3].getKategori();
        else if (namaMenu.equalsIgnoreCase(menu[4].getNama())) return menu[4].getKategori();
        else if (namaMenu.equalsIgnoreCase(menu[5].getNama())) return menu[5].getKategori();
        else if (namaMenu.equalsIgnoreCase(menu[6].getNama())) return menu[6].getKategori();
        else if (namaMenu.equalsIgnoreCase(menu[7].getNama())) return menu[7].getKategori();
        else return "Unknown"; 
    }

    
    public static void hitungDanCetakStruk(Menu[] menu,
                                          String nama1, int qty1,
                                          String nama2, int qty2,
                                          String nama3, int qty3,
                                          String nama4, int qty4) {
        
        int harga1 = getHargaMenu(menu, nama1);
        int harga2 = getHargaMenu(menu, nama2);
        int harga3 = getHargaMenu(menu, nama3);
        int harga4 = getHargaMenu(menu, nama4);

        int total1 = harga1 * qty1;
        int total2 = harga2 * qty2;
        int total3 = harga3 * qty3;
        int total4 = harga4 * qty4;

        int totalBiayaKeseluruhan = total1 + total2 + total3 + total4;
        
        double diskonPersen = 0;
        int diskonBOGO = 0;
        String infoBOGO = "Tidak ada";
        
        final int BIAYA_PELAYANAN = 20000;
        final double PAJAK_RATE = 0.10; 

        // Indikator 3: Struktur Keputusan (if)
        if (totalBiayaKeseluruhan > 100000) {
            diskonPersen = totalBiayaKeseluruhan * 0.10;
        }

        // Indikator 3: Struktur Keputusan (if)
        if (totalBiayaKeseluruhan > 50000) {
            
            // Indikator 3: Ini adalah contoh Nested If
            if (getKategoriMenu(menu, nama1).equals("Minuman") && qty1 > 0) {
                diskonBOGO = harga1;
                infoBOGO = "Gratis 1 " + nama1;
            } else if (getKategoriMenu(menu, nama2).equals("Minuman") && qty2 > 0) {
                diskonBOGO = harga2;
                infoBOGO = "Gratis 1 " + nama2;
            } else if (getKategoriMenu(menu, nama3).equals("Minuman") && qty3 > 0) {
                diskonBOGO = harga3;
                infoBOGO = "Gratis 1 " + nama3;
            } else if (getKategoriMenu(menu, nama4).equals("Minuman") && qty4 > 0) {
                diskonBOGO = harga4;
                infoBOGO = "Gratis 1 " + nama4;
            }
        }
        
        
        double totalSetelahDiskon = totalBiayaKeseluruhan - diskonPersen - diskonBOGO;
        double biayaPajak = totalSetelahDiskon * PAJAK_RATE;
        double totalAkhir = totalSetelahDiskon + biayaPajak + BIAYA_PELAYANAN;

        
        System.out.println("\n\n========= STRUK PEMBAYARAN =========");
        System.out.println("Item                Total");
        System.out.println("------------------------------------");

        // Indikator 3: Struktur Keputusan (if)
        if (qty1 > 0 && harga1 > 0) {
            System.out.println(nama1 + " (" + qty1 + "x" + harga1 + ") \tRp " + total1);
        }
        // Indikator 3: Struktur Keputusan (if)
        if (qty2 > 0 && harga2 > 0) {
            System.out.println(nama2 + " (" + qty2 + "x" + harga2 + ") \tRp " + total2);
        }
        // Indikator 3: Struktur Keputusan (if)
        if (qty3 > 0 && harga3 > 0) {
            System.out.println(nama3 + " (" + qty3 + "x" + harga3 + ") \tRp " + total3);
        }
        // Indikator 3: Struktur Keputusan (if)
        if (qty4 > 0 && harga4 > 0) {
            System.out.println(nama4 + " (" + qty4 + "x" + harga4 + ") \tRp " + total4);
        }

        System.out.println("------------------------------------");
        System.out.println("Subtotal \t\t\tRp " + totalBiayaKeseluruhan);
        
        // Indikator 3: Struktur Keputusan (if)
        if (diskonPersen > 0) {
            System.out.println("Diskon 10% (>100k) \t\t-Rp " + (int)diskonPersen);
        }
        // Indikator 3: Struktur Keputusan (if)
        if (diskonBOGO > 0) {
            System.out.println("Penawaran BOGO (>50k) \t-Rp " + diskonBOGO);
            System.out.println("  (" + infoBOGO + ")");
        }

        System.out.println("Subtotal (Diskon) \t\tRp " + (int)totalSetelahDiskon);
        System.out.println("Pajak (10%) \t\t\tRp " + (int)biayaPajak);
        System.out.println("Biaya Pelayanan \t\tRp " + BIAYA_PELAYANAN);
        System.out.println("====================================");
        System.out.println("TOTAL AKHIR \t\t\tRp " + (int)totalAkhir);
        System.out.println("====================================");
        System.out.println("    Terima Kasih Atas Kunjungan Anda!   ");
    }
}