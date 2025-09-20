package BuildClass;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy {
	// Thuoc tinh
	private ArrayList<BienLai> ds140;

	// Phuong thuc
	// Ham khoi tao
	public QuanLy() {
		ds140 = new ArrayList<BienLai>(10);
	}

	// Ham them bien lai vao danh sach
	public void themBienLai(BienLai bienLai140) {
		ds140.add(bienLai140);
	}

	// Ham nhap danh sach
	public void nhapDanhSach(Scanner sc140) {
		BienLai bienLai140;
		System.out.print("Nhap vao so luong bien lai: ");
		int n140 = sc140.nextInt();
		sc140.nextLine();
		System.out.println("Nhap vao danh sach bien lai:");
		for (int i140 = 0; i140 < n140; i140++) {
			System.out.println("Bien lai thu " + (i140 + 1) + " la:");
			bienLai140 = new BienLai();
			bienLai140.nhapThongTin(sc140);

			themBienLai(bienLai140);
		}
	}

	// Ham hien thi danh sach
	public void hienThiDanhSach() {
		for (int i140 = 0; i140 < ds140.size(); i140++) {
			System.out.println("Bien lai thu " + (i140 + 1) + " la:");
			ds140.get(i140).hienThiThongTin();
			System.out.println();
		}
	}
}