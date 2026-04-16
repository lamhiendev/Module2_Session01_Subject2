package demo;

import java.util.Scanner;

public class ToanTu {
    public static void main(String[] args) {
        int firstNumber, secondNumber;
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap vao so thu 1: ");
        firstNumber = sc.nextInt();
        System.out.print("Nhap vao so thu 2: ");
        secondNumber = sc.nextInt();
        System.out.println("Gia tri cua 2 so la: "+firstNumber+"\t" + secondNumber);
        System.out.println("tổng của firstNumber và secondNumber: " + (firstNumber+secondNumber));
        System.out.println("hiệu của firstNumber và secondNumber: " + (firstNumber-secondNumber));
        System.out.println("tích của firstNumber và secondNumber: " + (firstNumber*secondNumber));
        System.out.println("thương của firstNumber chia cho secondNumber: "+(firstNumber/secondNumber));
        System.out.println("phần dư khi chia firstNumber cho secondNumber: "+(firstNumber%secondNumber));
    }
}
