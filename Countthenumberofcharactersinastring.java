package Assignments_7;

import java.util.Scanner;

public class Countthenumberofcharactersinastring {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap vao chuoi: ");
        String str = sc.nextLine();
        int count = str.length();
        System.out.println("So ky tu chuoi la: " + count);
    }
}
