package brother.market;

public class DoUong extends HangHoa {
    private String Loai_Nuoc;  // ví dụ: Nước ngọt, Nước suối, Bia, Rượu
    private int Dung_Tich;     // dung tích (ml)

    public DoUong(String Ma_Hang_Hoa, String Ten_Hang_Hoa, String Nha_Cung_Cap,
                  double Gia_Nhap, int So_Luong_Kho,
                  String Loai_Nuoc, int Dung_Tich) {
        super(Ma_Hang_Hoa, Ten_Hang_Hoa, Nha_Cung_Cap, Gia_Nhap, So_Luong_Kho);
        this.Loai_Nuoc = Loai_Nuoc;
        this.Dung_Tich = Dung_Tich;
    }

    public String getLoai_Nuoc() {
        return Loai_Nuoc;
    }

    public void setLoai_Nuoc(String Loai_Nuoc) {
        this.Loai_Nuoc = Loai_Nuoc;
    }

    public int getDung_Tich() {
        return Dung_Tich;
    }

    public void setDung_Tich(int Dung_Tich) {
        this.Dung_Tich = Dung_Tich;
    }

    @Override
    public String getThongTinChiTiet() {
        return String.format(
                "Đồ uống | Loại: %s | Dung tích: %d ml",
                Loai_Nuoc, Dung_Tich
        );
    }
}
