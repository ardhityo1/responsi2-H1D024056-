class Member extends Customer {

    private int poinReward;
    private String levelKeanggotaan;

    public Member(String nama, String IdCustomer, int totalBelanja, int poinReward, String levelKeanggotaan) {
        super(nama, IdCustomer, totalBelanja);

        this.poinReward = poinReward;
        this.levelKeanggotaan = levelKeanggotaan;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Status: Member");

        super.tampilkanInfo();

        System.out.println("Poin Reward: " + poinReward + " | Level: " + levelKeanggotaan);
    }
}