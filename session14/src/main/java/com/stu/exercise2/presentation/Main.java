package com.stu.exercise2.presentation;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Integer> validNumbers = new ArrayList<>();

        int invalidCount = 0;
        System.out.println("Nhập các chuỗi (gõ exit để kết thúc)");

        while (true)
        {
            System.out.print("Nhập chuỗi: ");
            String input = scanner.nextLine();

            if(input.equalsIgnoreCase("exit"))
            {
                break;
            }

            try
            {
                int number = Integer.parseInt(input);
                validNumbers.add(number);
                System.out.println(input + " là số nguyên hợp lệ");
            }
            catch (NumberFormatException e)
            {
                invalidCount++;
                System.out.println(input + " không phải số nguyên hợp lệ");
            }
        }

        System.out.println("\n===== KẾT QUẢ =====");
        System.out.println("Số lượng chuỗi hợp lệ: " + validNumbers.size());
        System.out.println("Số lượng chuỗi không hợp lệ: " + invalidCount);
        System.out.println("Danh sách số nguyên hợp lệ:");

       validNumbers.forEach(System.out::println);
    }
}