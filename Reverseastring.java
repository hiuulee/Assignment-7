package Assignments_7;

import java.util.Scanner;

public class Reverseastring {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap vao mot chuoi: ");
        String chuoi = sc.nextLine();

        String chuoiDao = "";

        for (int i = chuoi.length() - 1; i >= 0; i--) {
            chuoiDao = chuoiDao + chuoi.charAt(i);
        }

        System.out.println("Chuoi dao nguoc la: " + chuoiDao);
    }
}
