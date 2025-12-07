interface AksesSistem {
    // Method Abstrak (Wajib)
    void login(String pin); // Proses masuk sistem menggunakan PIN rahasia. [cite: 12]
    void logout(); // Proses keluar dari sistem. [cite: 12]

    // Default Method (Opsional)
    default String getRoleAkses() {
        // Mengembalikan peran akses standar. [cite: 12]
        return "Staff Biasa";
    }
}