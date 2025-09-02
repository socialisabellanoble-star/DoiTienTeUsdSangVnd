package Doiusa;

import java.text.DecimalFormat;
import java.util.Scanner;

public class DoiTienUsaSangVnd {

	public DoiTienUsaSangVnd() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    /*
     * bước 1: khai báo biến và hằng số
     * bước 2: thông báo Đổi tiền USD ra vnd và nhập số USD cần đổi
     * bước 3: lấy dữ liệu nhập vào cho biến số USD từ bàn phím
     * bước 4: double soTienVnd
     * bước 5: in kết quả số USD ra VND ra màn hình máy tính
     * 
     * */ 
        final double TY_GIA = 23.500;

        Scanner scanner = new Scanner(System.in);

       
        System.out.println("Đổi tiền USD => VND");
        System.out.print("Vui lòng nhập số USD cần đổi: ");
        double soUSD = scanner.nextDouble();

        double soVND = soUSD * TY_GIA;

        DecimalFormat dinhDang = new DecimalFormat("#.##");
        String ketQuaVND = dinhDang.format(soVND);

        System.out.println("Số VND sau khi đổi là: " + ketQuaVND + " vnđ");

       
       
       
	}

}
