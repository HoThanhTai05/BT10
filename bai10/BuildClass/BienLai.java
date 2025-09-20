package BuildClass;

import java.util.Scanner;

public class BienLai extends KhachHang {
	// Thuoc tinh
	private int chiSoMoi140;
	private int chiSoCu140;
	private double tien140;

	// Phuong thuc
	// Ham khoi tao khong doi so
	public BienLai() {

	}

	// Ham khoi tao co doi so
	public BienLai(int chiSoMoi, int chiSoCu, double tien) {
		this.chiSoMoi140 = chiSoMoi;
		this.chiSoCu140 = chiSoCu;
		this.tien140 = tien;
	}

	public BienLai(String tenChuHo, int chiSoMoi, int chiSoCu, double tien) {
		this.tenChuHo140 = tenChuHo;
		this.chiSoMoi140 = chiSoMoi;
		this.chiSoCu140 = chiSoCu;
		this.tien140 = tien;
	}

	// Ham nhap
	public void nhapThongTin(Scanner sc140) {
		super.nhapThongTin(sc140);
		System.out.print("\tNhap chi so moi: ");
		chiSoMoi140 = sc140.nextInt();
		sc140.nextLine();
		System.out.print("\tNhap chi so cu: ");
		chiSoCu140 = sc140.nextInt();
		sc140.nextLine();
		tien140 = (chiSoMoi140 - chiSoCu140) * 750;
	}

	// Ham hien thi
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tChi so moi: " + chiSoMoi140);
		System.out.println("\tChi so cu: " + chiSoCu140);
		System.out.println("\tTien: " + tien140);
	}
}