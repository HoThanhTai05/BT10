package BuildClass;

import java.util.Scanner;

public class KhachHang {
	// Thuoc tinh
	protected String tenChuHo140;
	protected int soNha140;
	protected String maCongTo140;

	// Phuong thuc
	// Ham khoi tao khong doi so
	public KhachHang() {

	}

	// Ham khoi tao co doi so
	public KhachHang(String tenChuHo, int soNha, String maCongTo) {
		this.tenChuHo140 = tenChuHo;
		this.soNha140 = soNha;
		this.maCongTo140 = maCongTo;
	}

	// Ham nhap
	public void nhapThongTin(Scanner sc140) {
		System.out.print("\tNhap ten chu ho: ");
		tenChuHo140 = sc140.nextLine();
		System.out.print("\tNhap so nha: ");
		soNha140 = sc140.nextInt();
		sc140.nextLine();
		System.out.print("\tNhap ma cong to: ");
		maCongTo140 = sc140.nextLine();
	}

	// Hm hien thi
	public void hienThiThongTin() {
		System.out.println("\tTen chu ho: " + tenChuHo140);
		System.out.println("\tSo nha: " + soNha140);
		System.out.println("\tMa cong to: " + maCongTo140);
	}
}