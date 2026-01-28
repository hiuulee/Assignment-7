package Assignments_7;

import java.util.Scanner;

public class Removeextraspacesfromastring {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap vao mot chuoi: ");
        String chuoi = sc.nextLine();

        String ketQua = "";
        boolean laKhoangTrang = false;

        for (int i = 0; i < chuoi.length(); i++) {
            char kyTu = chuoi.charAt(i);

            if (kyTu != ' ') {
                ketQua = ketQua + kyTu;
                laKhoangTrang = false;
            } else {
                if (!laKhoangTrang && ketQua.length() > 0) {
                    ketQua = ketQua + ' ';
                    laKhoangTrang = true;
                }
            }
        }
        System.out.println("Chuoi sau khi xoa khoang trang du:");
        System.out.println(ketQua);
    }
}
