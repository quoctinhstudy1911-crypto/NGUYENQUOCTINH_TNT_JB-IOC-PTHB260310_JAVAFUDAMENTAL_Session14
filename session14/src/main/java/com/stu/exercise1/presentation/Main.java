package com.stu.exercise1.presentation;

import com.stu.exercise1.entity.InvalidPrimeNumberException;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    // Hàm kiểm tra số nguyên tố
    // Phải lớn hơn 1 vậy vòng lặp lập từ 2 đi
    // Chia hết cho 1 và chính nó

    // Điều kiện dự liệu vào hợp lệ
    // number = 3 => 3/1 3/2 3/3 => là số nguyên tố
    public static  boolean   isPrimeNumber (double number )
    {
        if( number== 2) return true;

        int count = 0;
        for (int i = 1; i <= number ; i++) {
            if(number % i==0) count ++;
        }
        return count == 2;
    }
    public static void validateNumber(double number) throws InvalidPrimeNumberException
    {
        if( number % 1 != 0 )
        {
            throw new InvalidPrimeNumberException("Số nhập vào phải là số nguyên");
        }
        if(number <= 1)
        {
            throw new InvalidPrimeNumberException("Số nhập vào phải lớn hơn 1"
            );
        }
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Nhập vào số cần kiểm tra: ");
            double number = scanner.nextDouble();
            validateNumber(number);

            System.out.println("Kiểm tra số "+ number+ " là số nguyên tố không: " + isPrimeNumber(number));

        }
        catch (InputMismatchException e)
            {
                System.out.println("Phải nhập số nguyên");
            }
        catch (InvalidPrimeNumberException e)
            {
                System.out.println(e.getMessage());
            }


    }
}