public class UjiSDM {

    public static void main(String[] args) {
        System.out.println("=== PENGUJIAN PROGRAMMER MAGANG ===");

        // 1. Membuat objek ProgrammerMagang
        ProgrammerMagang andi = new ProgrammerMagang("Andi", 50000.0, "1234");

        // 2. Menghitung gaji Andi untuk 160 jam kerja
        andi.hitungGaji(160);

        // 3. Mengecek status cuti Andi (menggunakan method default yang sudah di-override)
        System.out.println("Status Cuti: " + andi.getStatusCuti());

        // 4. Mencoba login menggunakan PIN yang salah ("9999")
        andi.login("9999");

        // 5. Mencoba login menggunakan PIN yang benar ("1234")
        andi.login("1234");

        // 6. Mengecek peran akses (role) yang dimiliki Andi (menggunakan method default yang sudah di-override)
        System.out.println("Role Akses: " + andi.getRoleAkses());

        // 7. Memperpanjang masa kontrak Andi selama 6 bulan
        andi.perpanjangKontrak(6);

        // 8. Coba logout
        andi.logout();
    }
}