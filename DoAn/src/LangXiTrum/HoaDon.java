package LangXiTrum;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Scanner;

public class HoaDon {
    private String maHD;
    private String maNV;
    private String maKH;
    private String ngayLap;
    private DanhSachSanPham dsSP;
    Scanner sc = new Scanner(System.in);
    private ChiTietHoaDon[] dsct = new ChiTietHoaDon[0];

    // constructor
    public HoaDon() {

    }

    public HoaDon(DanhSachSanPham dsSP) {
        this.dsSP = dsSP;
    }

    public HoaDon(String maHD, String maNV, String maKH, String ngayLap) {
        this.maHD = maHD;
        this.maNV = maNV;
        this.maKH = maKH;
        this.ngayLap = ngayLap;
    }

    // them cthd co tham so
    public void themCTHD(String maHD, String maSP, String tenSP, int soLuong, double donGia) {
        int size = dsct.length;
        dsct = Arrays.copyOf(dsct, size + 1);
        dsct[size] = new ChiTietHoaDon(maHD, maSP, tenSP, soLuong, donGia);
    }

    // them cthd khong tham so
    public void themCTHD() {
        System.out.print("Nhap ma hoa don: ");
        this.maHD = sc.nextLine();
        System.out.print("Nhap ma nhan vien: ");
        this.maNV = sc.nextLine();
        System.out.print("Nhap ma khach hang: ");
        this.maKH = sc.nextLine();
        System.out.print("Nhap ngay lap don: ");
        this.ngayLap = sc.nextLine();
        System.out.print("Nhap so luong chi tiet hoa don: ");
        int count = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < count; i++) {
            System.out.print("Nhap ma san pham: ");
            String maSP = sc.nextLine();
            SanPham sp = dsSP.timSPtheoMaSp(maSP);
            if (sp != null) {
                System.out.print("Nhap so luong: ");
                int soLuong = sc.nextInt();
                sc.nextLine();
                double donGia = sp.getDonGia();

                ChiTietHoaDon cthd = new ChiTietHoaDon(maHD, maSP, sp.getTenSP(), soLuong, donGia);
                dsct = Arrays.copyOf(dsct, dsct.length + 1);
                dsct[dsct.length - 1] = cthd;
            } else {
                System.out.println("Khong tim thay san pham, vui long nhap lai!");
                i--;
            }
        }
    }

    // hien thi
    public void hienThi() {
        System.out.println("========== Thong tin hoa don ==========");
        System.out.println("Ma hoa don: " + maHD);
        System.out.println("Ma nhan vien: " + maNV);
        System.out.println("Ma khach hang: " + maKH);
        System.out.println("Ngay lap hoa don: " + ngayLap);
        System.out.printf("%-10s %-20s %5s %10s %12s\n", "Ma SP", "Ten SP", "SL", "Don gia", "Thanh tien");
        for (ChiTietHoaDon c : dsct) {
            c.hienThi();
        }
        System.out.println("--------------------------------------");
        System.out.printf("Tong cong: %.2f\n", getTongTien());
    }

    // getter
    public String getMaHD() {
        return maHD;
    }

    public String getMaNV() {
        return maNV;
    }

    public String getMaKH() {
        return maKH;
    }

    public String getNgayLap() {
        return ngayLap;
    }

    public double getTongTien() {
        double tongTien = 0;
        for (ChiTietHoaDon cthd : dsct) {
            tongTien += cthd.getThanhTien();
        }
        return tongTien;
    }

    public ChiTietHoaDon[] getCthd() {
        return dsct;
    }

    // setter
    public void setMaHD(String maHD) {
        this.maHD = maHD;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public void setMaKH(String maKH) {
        this.maKH = maKH;
    }

    public void setNgayLap(String ngayLap) {
        this.ngayLap = ngayLap;
    }
}
