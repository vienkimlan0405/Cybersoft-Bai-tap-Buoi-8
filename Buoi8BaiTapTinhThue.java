package helloworld12;

import java.util.Scanner;

public class Buoi8BaiTapTinhThue {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập họ tên: ");
		String hoTen = scanner.next();
		
		System.out.println("Nhập tổng thu nhập năm: ");
		double thuNhap = scanner.nextDouble();
		
		System.out.println("Nhập số người phụ thuộc: ");
		int soNguoi = scanner.nextInt();
		
		// 1. Tính thu nhập chịu thuế (Đơn vị: Triệu đồng)
		double thuNhapChiuThue = thuNhap - 4 - soNguoi * 1.6;
		
		double thuePhaiTra = 0;
		
		// 2. Logic tính thuế theo bậc (Dựa trên bảng thuế suất)
		
		if (thuNhapChiuThue > 0) {
			if (thuNhapChiuThue <= 60) {
				thuePhaiTra = thuNhapChiuThue * 0.05;
			} else if (thuNhapChiuThue <= 120) {
				thuePhaiTra = thuNhapChiuThue * 0.1;
			} else if (thuNhapChiuThue <= 210) {
				thuePhaiTra = thuNhapChiuThue * 0.15;
			} else if (thuNhapChiuThue <= 384) {
				thuePhaiTra = thuNhapChiuThue * 0.2;
			} else if (thuNhapChiuThue <= 624) {
				thuePhaiTra = thuNhapChiuThue * 0.25;
			} else if (thuNhapChiuThue <= 960) {
				thuePhaiTra = thuNhapChiuThue * 0.3;
			} else {
				thuePhaiTra = thuNhapChiuThue * 0.35;
			}
		}
		
		// 3. Xuất kết quả
		System.out.println("Họ tên: " + hoTen);
		System.out.println("Thu Nhập chịu thuế: " + thuNhapChiuThue + " triệu");
		System.out.println("Thuế thu nhập phải trả: " + thuePhaiTra + " triệu");
		
		scanner.close();
	}
}
