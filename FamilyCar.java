class FamilyCar extends Kendaraan {
    int seat;

    public FamilyCar(String merk, String warna, String tipe, int seat) {
        super(merk, warna, tipe);
        this.seat = seat;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("👨‍👩‍👧 Kapasitas     : " + seat + " orang");
    }
}