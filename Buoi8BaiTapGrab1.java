package helloworld12;

import java.util.Scanner;

public class Buoi8BaiTapGrab1 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập loại xe (từ 1 đến 3: 1. GrabCar, 2. Grab SUV, 3. Grab SUV): ");
		int loaiXe = scanner.nextInt();
		
		if (loaiXe < 0 || loaiXe > 3) {
			System.out.println("Vui lòng nhập từ 1 đến 3");
		}
		
		System.out.println("Nhập số km đi được: ");
		double soKm = scanner.nextInt();
		
		System.out.println("Nhập thời gian đi được: ");
		int thoiGian = scanner.nextInt();
		
		double tongTien = 0;
		
		// Tính toán dựa trên loại xe
		switch (loaiXe) {
		case 1: // GrabCar
			tongTien = tinhTienXe(soKm, thoiGian, 8000, 7500, 7000, 2000);
			System.out.println("Hóa đơn GrabCar");
			break;
			
		case 2: // Grab SUV
			tongTien = tinhTienXe(soKm, thoiGian, 9000, 8500, 8000, 3000);
			System.out.println("Hóa đơn Grab SUV");
			break;
			
		case 3: // GrabBlack
			tongTien = tinhTienXe(soKm, thoiGian, 10000, 9500, 9000, 3500);
			System.out.println("Hóa đơn GrabBlack");
			break;
			
		default:
			System.out.println("Giá trị bạn chọn không tồn tai");
		}
		
		System.out.println("Số km" + soKm + " km");
		System.out.println("Thời gian chờ: " + thoiGian + " phút");
		System.out.println("Tổng tiền: " + tongTien + " VNĐ");
		
		scanner.close();
	}
	
	// Công thức tính giá tiền
	public static double tinhTienXe(double km, int phutCho, int gia1, int gia2, int gia3, int giaCho) {
		double tienKm = 0;
		
		if (km < 1) {
			tienKm = km * gia1;
		} else if (km <= 19) {
			tienKm = 1 * gia1 + (km - 1) * gia2;
		} else {
			tienKm = 1 * gia1 + 18 * gia2 + (km - 19) * gia3;
		}
		
		// Tính tiền chờ (cứ mỗi 3 phút tính một lần tiền chờ
		double tienCho = (phutCho / 3) * giaCho;
		
		return tienKm + tienCho;
	}
}
