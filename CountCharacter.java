package Assignments_7;

import java.util.Scanner;

public class CountCharacter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chuoi: ");
        String chuoi = sc.nextLine();

        System.out.print("Nhap ky tu dem: ");
        char kyTu = sc.next().charAt(0);

        int dem = 0;

        for (int i = 0; i < chuoi.length(); i++) {
            if (chuoi.charAt(i) == kyTu) {
                dem++;
            }
        }

        System.out.println("So lan xuat hien: " + dem);
    }
}
