public class KhachHang {
    private String hoTen;
    private String soNha;
    private String maCongTo;

    public KhachHang() {}

    public KhachHang(String hoTen, String soNha, String maCongTo) {
        this.hoTen = hoTen;
        this.soNha = soNha;
        this.maCongTo = maCongTo;
    }

    public void hienThiThongTin() {
        System.out.println("Ho ten chu ho: " + hoTen);
        System.out.println("So nha: " + soNha);
        System.out.println("Ma cong to: " + maCongTo);
    }
}
