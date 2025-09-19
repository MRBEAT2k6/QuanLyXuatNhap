package brother.market;

public abstract class HangHoa {
    private String maHangHoa;  // đổi từ int sang String
    private String tenHangHoa;
    private String nhaCungCap;
    private double giaNhap;
    private int soLuong;

    public HangHoa(String maHangHoa, String tenHangHoa, String nhaCungCap,
                   double giaNhap, int soLuong) {
        this.maHangHoa = maHangHoa;
        this.tenHangHoa = tenHangHoa;
        this.nhaCungCap = nhaCungCap;
        this.giaNhap = giaNhap;
        this.soLuong = soLuong;
    }

    // Getter & Setter
    public String getMaHangHoa() {
        return maHangHoa;
    }

    public String getTenHangHoa() {
        return tenHangHoa;
    }

    public String getNhaCungCap() {
        return nhaCungCap;
    }

    public double getGiaNhap() {
        return giaNhap;
    }

    public int getSoLuong() {
        return soLuong;
    }

    // Abstract method để các lớp con triển khai chi tiết
    public abstract String getThongTinChiTiet();

    @Override
    public String toString() {
        return String.format("Mã: %s | Tên: %s | NCC: %s | Giá nhập: %.2f | SL: %d",
                maHangHoa, tenHangHoa, nhaCungCap, giaNhap, soLuong);
    }
}
