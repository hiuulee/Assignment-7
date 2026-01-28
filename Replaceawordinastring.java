package Assignments_7;

import java.util.Scanner;

public class Replaceawordinastring {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chuoi: ");
        String chuoi = sc.nextLine();

        System.out.print("Nhap tu can thay the: ");
        String tuCu = sc.nextLine();

        System.out.print("Nhap tu thay the moi: ");
        String tuMoi = sc.nextLine();

        String ketQua = chuoi.replace(tuCu, tuMoi);

        System.out.println("chuoi sau khi thay the: " + ketQua);
    }
}
