package brother.market;

public class DoGiaDung extends HangHoa {
    private String Chat_Lieu;
    private int Bao_Hanh;

    public DoGiaDung(String Ma_Hang_Hoa, String Ten_Hang_Hoa, String Nha_Cung_Cap,
                     double Gia_Nhap, int So_Luong_Kho,
                     String Chat_Lieu, int Bao_Hanh) {
        super(Ma_Hang_Hoa, Ten_Hang_Hoa, Nha_Cung_Cap, Gia_Nhap, So_Luong_Kho);
        this.Chat_Lieu = Chat_Lieu;
        this.Bao_Hanh = Bao_Hanh;
    }

    public String getChat_Lieu() {
        return Chat_Lieu;
    }

    public void setChat_Lieu(String Chat_Lieu) {
        this.Chat_Lieu = Chat_Lieu;
    }

    public int getBao_Hanh() {
        return Bao_Hanh;
    }

    public void setBao_Hanh(int Bao_Hanh) {
        this.Bao_Hanh = Bao_Hanh;
    }

    @Override
    public String getThongTinChiTiet() {
        return String.format("Đồ gia dụng | Chất liệu: %s | Bảo hành: %d tháng", Chat_Lieu, Bao_Hanh);
    }
}
