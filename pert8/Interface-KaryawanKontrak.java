interface KaryawanKontrak {
    // Method Abstrak (Wajib)
    double hitungGaji(int jamKerja); // Menghitung total gaji bulanan berdasarkan jam kerja. [cite: 9]
    void perpanjangKontrak(int durasiBulan); // Mencatat perpanjangan kontrak. [cite: 9]

    // Default Method (Opsional)
    default String getStatusCuti() {
        // Mengembalikan status cuti standar perusahaan. [cite: 9]
        return "Tersedia 12 hari";
    }
}