package Assignments_7;

import java.util.Scanner;

public class Countthenumberofwordsinastring {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap vao 1 chuoi: ");
        String chuoi = sc.nextLine();

        chuoi = chuoi.trim();
        String[] cacTu = chuoi.split(" ");
        int soTu = cacTu.length;

        System.out.println("So tu trong chuoi la: " + soTu);
    }
}
