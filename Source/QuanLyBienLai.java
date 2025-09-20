import java.util.Scanner;

public class QuanLyBienLai {
    private BienLai[] dsBienLai;
    private int soLuong;

    public void nhapDanhSach() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so luong bien lai: ");
        soLuong = sc.nextInt();
        sc.nextLine();

        dsBienLai = new BienLai[soLuong];

        for (int i = 0; i < soLuong; i++) {
            System.out.println("\nNhap thong tin bien lai thu " + (i+1));

            System.out.print("Ho ten chu ho: ");
            String hoTen = sc.nextLine();

            System.out.print("So nha: ");
            String soNha = sc.nextLine();

            System.out.print("Ma cong to: ");
            String maCongTo = sc.nextLine();

            System.out.print("Chi so cu: ");
            int chiSoCu = sc.nextInt();

            System.out.print("Chi so moi: ");
            int chiSoMoi = sc.nextInt();
            sc.nextLine(); 

            KhachHang kh = new KhachHang(hoTen, soNha, maCongTo);
            dsBienLai[i] = new BienLai(kh, chiSoCu, chiSoMoi);
        }
    }

    public void hienThiDanhSach() {
        System.out.println("\n===== DANH SACH BIEN LAI =====");
        for (BienLai bl : dsBienLai) {
            bl.hienThiThongTin();
            System.out.println("--------------------------------");
        }
    }
}
