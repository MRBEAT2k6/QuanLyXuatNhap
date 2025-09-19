package brother.market;

import java.time.LocalDate;

public class ThucPham extends HangHoa {
    private LocalDate Ngay_San_Xuat;
    private LocalDate Han_Su_Dung;

    public ThucPham(String Ma_Hang_Hoa, String Ten_Hang_Hoa, String Nha_Cung_Cap,
                    double Gia_Nhap, int So_Luong_Kho,
                    LocalDate Ngay_San_Xuat, LocalDate Han_Su_Dung) {
        super(Ma_Hang_Hoa, Ten_Hang_Hoa, Nha_Cung_Cap, Gia_Nhap, So_Luong_Kho);
        this.Ngay_San_Xuat = Ngay_San_Xuat;
        this.Han_Su_Dung = Han_Su_Dung;
    }

    public LocalDate getNgay_San_Xuat() {
        return Ngay_San_Xuat;
    }

    public void setNgay_San_Xuat(LocalDate Ngay_San_Xuat) {
        this.Ngay_San_Xuat = Ngay_San_Xuat;
    }

    public LocalDate getHan_Su_Dung() {
        return Han_Su_Dung;
    }

    public void setHan_Su_Dung(LocalDate Han_Su_Dung) {
        this.Han_Su_Dung = Han_Su_Dung;
    }

    @Override
    public String getThongTinChiTiet() {
        return String.format("Thực phẩm | Ngày SX: %s | HSD: %s", Ngay_San_Xuat, Han_Su_Dung);
    }
}
