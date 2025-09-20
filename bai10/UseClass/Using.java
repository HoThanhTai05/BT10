package UseClass;

import java.util.Scanner;

import BuildClass.QuanLy;

public class Using {

	public static void main(String[] args) {
		Scanner sc140 = new Scanner(System.in);

		QuanLy ql140 = new QuanLy();
		ql140.nhapDanhSach(sc140);

		System.out.println("Danh sach bien lai cua cac ho gia dinh la:");
		ql140.hienThiDanhSach();

		sc140.close();
	}

}