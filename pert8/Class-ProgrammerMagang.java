class ProgrammerMagang implements KaryawanKontrak, AksesSistem {
    // Atribut/State
    private String nama; // [cite: 17]
    private double gajiPerJam; // [cite: 18]
    private String pinRahasia; // [cite: 19]
    private boolean sedangLogin; // [cite: 20]

    // Constructor
    public ProgrammerMagang(String nama, double gajiPerJam, String pinRahasia) { // [cite: 22]
        this.nama = nama;
        this.gajiPerJam = gajiPerJam;
        this.pinRahasia = pinRahasia;
        this.sedangLogin = false; // Nilai default [cite: 22]
    }

    // --- Implementasi Method Wajib dari KaryawanKontrak ---

    @Override
    public double hitungGaji(int jamKerja) {
        // Hitung total gaji dengan rumus: jamKerja x gajiPerJam. [cite: 24]
        double totalGaji = jamKerja * gajiPerJam;
        return totalGaji;
    }

    @Override
    public void perpanjangKontrak(int durasiBulan) {
        // Implementasi dengan menampilkan pesan konfirmasi. [cite: 27]
        System.out.println("Kontrak diperpanjang " + durasiBulan + " bulan."); // [cite: 52]
    }

    // --- Implementasi Method Wajib dari AksesSistem ---

    @Override
    public void login(String pin) {
        // Mengecek apakah PIN yang dimasukkan sesuai dengan pinRahasia. [cite: 25]
        if (pin.equals(this.pinRahasia)) {
            this.sedangLogin = true; // Ubah sedangLogin menjadi true. [cite: 26]
            System.out.println("Login Berhasil. Selamat datang, " + this.nama + "!"); // [cite: 26, 50]
        } else {
            System.out.println("Login Gagal: PIN salah."); // Tampilkan pesan gagal. [cite: 26, 49]
        }
    }

    @Override
    public void logout() {
        // Implementasi dengan menampilkan pesan konfirmasi. [cite: 27]
        this.sedangLogin = false;
        System.out.println(this.nama + " berhasil logout."); // [cite: 53]
    }

    // --- Override Method Default ---

    @Override
    public String getRoleAkses() {
        // Override getRoleAkses() agar mengembalikan nilai: "Magang IT". [cite: 29, 51]
        return "Magang IT";
    }

    @Override
    public String getStatusCuti() {
        // Override getStatusCuti() agar mengembalikan nilai: "Tersedia 5 hari". [cite: 30, 48]
        return "Tersedia 5 hari";
    }
}