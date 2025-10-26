package LangXiTrum;

import java.util.Scanner;

public class menu {
    Scanner sc = new Scanner(System.in);
    private DanhSachSanPham dsSanPham = new DanhSachSanPham();
    private DanhSachHoaDon dsHoaDon = new DanhSachHoaDon();
    private DanhSachConNguoi dsConNguoi = new DanhSachConNguoi();

    // Constructor
    public menu() {
        dsConNguoi.docTuFile();
        dsSanPham.docTuFile();
        dsHoaDon.docTuFile();
    }

    // =============================
    // 🔹 MENU CHINH
    // =============================
    public void menuChinh() {
        int choice;
        do {
            System.out.println("╔═══════════════════════════════════╗");
            System.out.println("║         MENU QUAN LY CHINH        ║");
            System.out.println("╠═══════════════════════════════════╣");
            System.out.println("║ 1. Quan ly san pham               ║");
            System.out.println("║ 2. Quan ly hoa don & chi tiet hd  ║");
            System.out.println("║ 3. Quan ly phieu nhap & chi tiet  ║");
            System.out.println("║ 4. Quan ly khach hang             ║");
            System.out.println("║ 5. Quan ly nhan vien              ║");
            System.out.println("║ 0. Ket thuc chuong trinh          ║");
            System.out.println("╚═══════════════════════════════════╝");
            System.out.print("-> Moi ban chon: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    menuSanPham();
                    break;
                case 2:
                    menuHoaDon(dsSanPham);
                    break;
                case 3:
                    menuPhieuNhap();
                    break;
                case 4:
                    menuKhachHang();
                    break;
                case 5:
                    menuNhanVien();
                    break;
                case 0:
                    System.out.println("-> Thoat chuong trinh. Tam biet!");
                    break;
                default:
                    System.out.println("⚠️ Lua chon khong hop le, vui long thu lai!");
            }

        } while (choice != 0);
    }

    // =============================
    // 🔸 MENU NHAN VIEN
    // =============================
    private void menuNhanVien() {
        int choice;
        do {
            System.out.println("\n===== QUAN LY NHAN VIEN =====");
            System.out.println("1. Xem danh sach nhan vien");
            System.out.println("2. Them nhan vien");
            System.out.println("3. Xoa nhan vien");
            System.out.println("4. Sua thong tin nhan vien");
            System.out.println("5. Tim kiem nhan vien");
            System.out.println("0. Quay lai menu chinh");
            System.out.print("-> Moi ban chon: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("-> Danh sach nhan vien:");
                    dsConNguoi.xuatNhanVien();
                    break;
                case 2:
                    System.out.println("-> Them nhan vien:");
                    dsConNguoi.themNV();
                    break;
                case 3:
                    System.out.print("-> Nhap ma nhan vien can xoa: ");
                    String key = sc.nextLine();
                    dsConNguoi.xoaNV(key);
                    break;
                case 4:
                    System.out.print("-> Nhap ma nhan vien can sua: ");
                    String id = sc.nextLine();
                    dsConNguoi.suaNV(id);
                    break;
                case 5:
                    System.out.print("-> Nhap ma nhan vien can tim: ");
                    String keyID = sc.nextLine();
                    NhanVien nv = dsConNguoi.timNvMa(keyID);
                    if (nv != null)
                        System.out.println(nv);
                    else
                        System.out.println("⚠️ Khong tim thay nhan vien co ma: " + keyID);
                    break;
                case 0:
                    System.out.println("-> Quay lai menu chinh...");
                    break;
                default:
                    System.out.println("⚠️ Lua chon khong hop le!");
                    break;
            }
            System.out.println();
        } while (choice != 0);
    }

    // =============================
    // 🔸 MENU KHACH HANG
    // =============================
    private void menuKhachHang() {
        int choice;
        do {
            System.out.println("\n===== QUAN LY KHACH HANG =====");
            System.out.println("1. Xem danh sach khach hang");
            System.out.println("2. Them khach hang");
            System.out.println("3. Tim kiem khach hang theo ma");
            System.out.println("4. Tim kiem khach hang theo ten");
            System.out.println("0. Quay lai menu chinh");
            System.out.print("-> Moi ban chon: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("-> Danh sach khach hang:");
                    dsConNguoi.xuatKhachHang();
                    break;
                case 2:
                    System.out.println("-> Them khach hang:");
                    dsConNguoi.themKH();
                    break;
                case 3:
                    System.out.print("-> Nhap ma khach hang can tim: ");
                    String maKH = sc.nextLine();
                    KhachHang kh1 = dsConNguoi.timKhMa(maKH);
                    if (kh1 != null)
                        System.out.println(kh1);
                    else
                        System.out.println("⚠️ Khong tim thay khach hang co ma: " + maKH);
                    break;
                case 4:
                    System.out.print("-> Nhap ten khach hang can tim: ");
                    String tenKH = sc.nextLine();
                    dsConNguoi.timKhTen(tenKH);
                    break;
                case 0:
                    System.out.println("-> Quay lai menu chinh...");
                    break;
                default:
                    System.out.println("⚠️ Lua chon khong hop le!");
                    break;
            }
            System.out.println();
        } while (choice != 0);
    }

    // =============================
    // 🔸 MENU SAN PHAM
    // =============================
    private void menuSanPham() {
        int choice;
        do {
            System.out.println("\n===== QUAN LY SAN PHAM =====");
            System.out.println("1. Xem danh sach san pham");
            System.out.println("2. Xoa san pham");
            System.out.println("3. Sua thong tin san pham");
            System.out.println("4. Tim kiem san pham");
            System.out.println("0. Quay lai menu chinh");
            System.out.print("-> Moi ban chon: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("-> Danh sach san pham:");
                    dsSanPham.xuat();
                    break;
                case 2:
                    System.out.print("-> Nhap ma san pham can xoa: ");
                    String maXoa = sc.nextLine();
                    dsSanPham.xoaSP(maXoa);
                    break;
                case 3:
                    System.out.print("-> Nhap ma san pham can sua: ");
                    String maSua = sc.nextLine();
                    dsSanPham.suaSP(maSua);
                    break;
                case 4:
                    System.out.print("-> Nhap ma san pham can tim: ");
                    String maTim = sc.nextLine();
                    SanPham sp = dsSanPham.timSPtheoMaSp(maTim);
                    if (sp != null)
                        System.out.println(sp);
                    else
                        System.out.println("⚠️ Khong tim thay san pham co ma: " + maTim);
                    break;
                case 0:
                    System.out.println("-> Quay lai menu chinh...");
                    break;
                default:
                    System.out.println("⚠️ Lua chon khong hop le!");
                    break;
            }
            System.out.println();
        } while (choice != 0);
    }

    private void menuPhieuNhap() {
        System.out.println("-> [Tinh nang quan ly phieu nhap dang phat trien]");
    }

    // =============================
    // 🔸 MENU HOA DON
    // =============================
    private void menuHoaDon(DanhSachSanPham dssp) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n===== QUAN LY HOA DON =====");
            System.out.println("1. Xem danh sach hoa don");
            System.out.println("2. Them hoa don moi");
            System.out.println("3. Doc file");
            System.out.println("0. Thoat");
            System.out.print("-> Chon chuc nang: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    dsHoaDon.hienThi();
                    break;
                case 2:
                    dsHoaDon.themHD(dssp);
                    break;
                case 3:
                    dsHoaDon.docTuFile();
                    break;
                case 0:
                    System.out.println("-> Thoat menu hoa don!");
                    break;
                default:
                    System.out.println("⚠️ Lua chon khong hop le!");
            }
        } while (choice != 0);
    }
}
