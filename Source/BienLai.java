public class BienLai {
    private KhachHang khachHang;
    private int chiSoCu;
    private int chiSoMoi;

    public BienLai() {}

    public BienLai(KhachHang khachHang, int chiSoCu, int chiSoMoi) {
        this.khachHang = khachHang;
        this.chiSoCu = chiSoCu;
        this.chiSoMoi = chiSoMoi;
    }

    public int tinhTienDien() {
        return (chiSoMoi - chiSoCu) * 750;
    }

    public void hienThiThongTin() {
        khachHang.hienThiThongTin();
        System.out.println("Chi so cu: " + chiSoCu);
        System.out.println("Chi so moi: " + chiSoMoi);
        System.out.println("Tien dien phai tra: " + tinhTienDien() + " VND");
    }
}
