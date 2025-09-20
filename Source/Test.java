import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QuanLyBienLai qlbl = new QuanLyBienLai();

        int choice;
        do {
            System.out.println("\n===== MENU QUAN LY BIEN LAI =====");
            System.out.println("1. Nhap danh sach bien lai");
            System.out.println("2. Hien thi danh sach bien lai");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    qlbl.nhapDanhSach();
                    break;
                case 2:
                    qlbl.hienThiDanhSach();
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh.");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (choice != 0);
    }

    //Mã SV: 23115053122312
}
