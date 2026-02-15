package helloworld12;

import java.util.Scanner;

public class Buoi8BaiTap {
	public static void main(String[] args) {
//		timSoLonNhat();
//		soChanHayLe();
//		tinhTong();
		tinhToanDonGian();
	}
	
	public static void timSoLonNhat() {
		// Xác định số nguyên lớn nhất
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập số nguyên a: ");
		int a = scanner.nextInt();
		
		System.out.println("Nhập số nguyên b: ");
		int b = scanner.nextInt();
		
		System.out.println("Nhập số nguyên c: ");
		int c = scanner.nextInt();
		
		int[] arr = {a, b, c};
		int max = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];
			}
		}
			
		// Xuất kết quả;
		System.out.println("Số nguyên lớn nhất: " + max);
		scanner.close();
	}
	
	public static void soChanHayLe() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập số nguyên: ");
		
		int n = scanner.nextInt();
		
		if (n % 2 == 0) {
			System.out.println("Số " + n + " là số chẵn");
		} else {
			System.out.println("Số " + n + " là số lẻ");
		}
		
		scanner.close();
	}
	
	public static void tinhTong() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập số nguyên a: ");
		int a = scanner.nextInt();
		
		System.out.println("Nhập số nguyên b: ");
		int b = scanner.nextInt();
		
		System.out.println("Nhập số nguyên c: ");
		int c = scanner.nextInt();
		
		int tongFor = a + b + c;
		System.out.println("Tổng: " + tongFor);
		
		scanner.close();
	}
	
	public static void tinhToanDonGian() {
		System.out.println("chọn phép tính bạn muốn thực hiện: 1. Phép cộng (+), 2. Phép trừ (-), 3. Phép nhân (*), 4. Phép chia (/)");
		Scanner scanner = new Scanner(System.in);
		int luaChon = scanner.nextInt();
		
		System.out.println("Nhập số nguyên a: ");
		int a = scanner.nextInt();
		
		System.out.println("Nhập số nguyên b: ");
		int b = scanner.nextInt();
		
		switch (luaChon) {
		case 1:
			System.out.println("Kết quả: " + tinhTong(a, b));
			break;
			
		case 2:
			System.out.println("Kết quả: " + tinhHieu(a, b));
			break;
			
		case 3:
			System.out.println("Kết quả: " + tinhTich(a, b));
			break;
			
		case 4:
			System.out.println("Kết quả: " + tinhThuong(a, b));
			break;
		}
		
		scanner.close();
	}
	
	// Các hàm xử lý riêng biệt
	public static int tinhTong(int a, int b) {
		return a + b;
	}
	
	public static int tinhHieu(int a, int b) {
		return a - b;
	}
	
	public static int tinhTich(int a, int b) {
		return a * b;
	}
	
	public static int tinhThuong(int a, int b) {
		return a / b;
	}
}
