package LangXiTrum;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class DanhSachHoaDon {
    private HoaDon[] dsHD;
    public void themHD(DanhSachSanPham dssp) {
    HoaDon hd = new HoaDon(dssp); // dùng danh sách gốc
    hd.themCTHD();
    // thêm vào mảng
    int size = dsHD.length;
    dsHD = Arrays.copyOf(dsHD, size + 1);
    dsHD[size] = hd;
}
    public void docTuFile() {
    try (BufferedReader br = new BufferedReader(new InputStreamReader(
            getClass().getResourceAsStream("hoaDon.txt"), "UTF-8"))) {
        String line;
        dsHD = new HoaDon[0];
        int size = 0;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(";");
            String maHD = parts[0];
            String maNV = parts[1];
            String maKH = parts[2];
            String ngayLap = parts[3];
            dsHD = Arrays.copyOf(dsHD, size + 1);
            dsHD[size++] = new HoaDon(maHD, maNV, maKH, ngayLap);
        }
        System.out.println("Doc du lieu thanh cong");
    } catch (IOException e) {
        System.out.println("Loi doc  file: " + e.getMessage());
    }
}
    public void hienThi() {
        System.out.println("========== Danh sach hoa don ==========");
        if (dsHD.length == 0) {
            System.out.println("Chua co hoa don nao.");
            return;
        }
        for (HoaDon hd : dsHD) {
            hd.hienThi();
        }
    }
}

