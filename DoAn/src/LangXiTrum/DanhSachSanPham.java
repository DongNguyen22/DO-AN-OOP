package LangXiTrum;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Scanner;

public class DanhSachSanPham {
    private SanPham[] ds;
    private int n;
    Scanner sc= new Scanner(System.in);
    // khoi tao
    public DanhSachSanPham(){
        ds=null;
        n=0;
    }
    //khoi tao n doi tuong dau tien bang cach nhap du lieu
    public void nhapTuBanPhim(int n){
        this.n=n;
        ds = new SanPham[n];
        for(int i=0;i<n;i++){
            System.out.println("nhap doi tuong thu "+(i+1)+" ");
                System.out.println("ban muon nhap Thuc an hay Thuc uong");
                System.out.println("1/them thuc an");
                System.out.println("2/them thuc uong");
                int choice=sc.nextInt();
                switch (choice) {
                    case 1:
                        ds[i]=new ThucAn();
                        ds[i].nhap();
                        break;
                    case 2:
                        ds[i]=new ThucUong();
                        ds[i].nhap();
                        break;
                    default:
                        break;
                }
        }
    }
    // khoi tao bang cach doc du lieu
    public void docTuFile() {
    try (BufferedReader br = new BufferedReader(
            new InputStreamReader(getClass().getResourceAsStream("sanPham.txt"), "UTF-8"))) {

        if (br == null) {
            System.out.println(" Khong tim thay file sanPham.txt!");
            return;
        }
        ds = new SanPham[0];
        int size = 0;
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(";");
            if (parts.length < 8) continue;
            String maLoai = parts[0];
            String maSP = parts[1];
            String tenSP = parts[2];
            int soLuong = Integer.parseInt(parts[3]);
            double donGia = Double.parseDouble(parts[4]);
            String dvt = parts[5];
            String tt1 = parts[6];
            String tt2= parts[7];

            ds = Arrays.copyOf(ds, size + 1);
            if (maLoai.equalsIgnoreCase("TA"))
                ds[size] = new ThucAn(maLoai, maSP, tenSP,soLuong, donGia, dvt, tt1, tt2);
            else
                ds[size] = new ThucUong(maLoai, maSP, tenSP,soLuong, donGia, dvt, tt1, tt2);
            size++;
        }
        n = size;
        System.out.println(" doc du lieu thanh cong so luong: " + n);
    } catch (Exception e) {
        System.out.println(" Lỗi đọc file: " + e.getMessage());
        ds = new SanPham[0];
        n = 0;
    }
}

    public boolean tonTaiMa(String maSP) {
    for (SanPham sp : ds) {
        if (sp.getMaSP().equalsIgnoreCase(maSP)) return true;
    }
    return false;
}
    //xuat danh sach 
    public void xuat() {
    if (n == 0) {
        System.out.println("Danh sach san pham trong.");
        return;
    }
    System.out.println("Danh muc san pham:");
    for (SanPham sp : ds) {
        System.out.println(sp);
    }
}

    //xoa san pham
    public void xoaSP(String id) {
    for (int i = 0; i < n; i++) {
            if (ds[i].getMaSP().equalsIgnoreCase(id)) {
                for (int j = i; j < n - 1; j++) {
                    ds[j] = ds[j + 1];
                }    
                ds=Arrays.copyOf(ds,--n);     
                break;            
            }
        }
    }
    // sua thong tin san pham
public void suaSP(String id) {
    boolean found = false;
    for (SanPham sp : ds) {
        if (sp.getMaSP().equalsIgnoreCase(id)) {
            found = true;
            System.out.println("\n--- SUA THONG TIN SAN PHAM ---");
            System.out.println("1. Sua ten san pham");
            System.out.println("2. Sua don gia");
            System.out.println("3. Sua don vi tinh");
            System.out.println("4. Sua ma loai");
            System.out.print("Chon: ");
            int key = sc.nextInt();
            sc.nextLine(); 

            switch (key) {
                case 1 : {
                    System.out.print("Nhap ten moi: ");
                    String tenMoi = sc.nextLine();
                    sp.setTenSP(tenMoi);
                    System.out.println("Da cap nhat ten san pham!");
                }
                break;
                case 2 : {
                    System.out.print("Nhap don gia moi: ");
                    double giaMoi = sc.nextDouble();
                    sc.nextLine();
                    sp.setDonGia(giaMoi);
                    System.out.println("Da cap nhat don gia!");
                }
                break;
                case 3 :{
                    System.out.print("Nhap don vi tinh moi: ");
                    String dvtMoi = sc.nextLine();
                    sp.setDvt(dvtMoi); 
                    System.out.println("Da cap nhat don vi tinh!");
                }
                break;
                case 4 : {
                    System.out.print("Nhap ma loai moi: ");
                    String loaiMoi = sc.nextLine();
                    sp.setMaLoai(loaiMoi); 
                    System.out.println("Da cap nhat ma loai!");
                }
                break;
            }
            break;
        }
    }
    if (!found) {
        System.out.println("Khong tim thay san pham co ma: " + id);
    }
}
    // tim sp theo maSP
   public SanPham timSPtheoMaSp(String key){
    for(SanPham sp : ds){
        if(sp.getMaSP().equals(key)){
            return sp;
        }
    }
    return null;
   }
}
