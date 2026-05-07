class SuperCar extends Kendaraan {
    int topSpeed;

    public SuperCar(String merk, String warna, String tipe, int topSpeed) {
        super(merk, warna, tipe);
        this.topSpeed = topSpeed;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("🔥 Top Speed      : " + topSpeed + " km/jam");
    }
}