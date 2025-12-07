class Customer {
    private String nama;
    private String IdCustomer;
    private int totalBelanja;

    public Customer(String nama, String IdCustomer, int totalBelanja) {
        this.nama = nama;
        this.IdCustomer = IdCustomer;
        this.totalBelanja = totalBelanja;
    }

    public void tampilkanInfo() {
        System.out.println("Status: Customer Biasa");
        System.out.println("Nama: " + nama + " | ID: " + IdCustomer + " | Total Belanja: Rp " + totalBelanja);
    }
}