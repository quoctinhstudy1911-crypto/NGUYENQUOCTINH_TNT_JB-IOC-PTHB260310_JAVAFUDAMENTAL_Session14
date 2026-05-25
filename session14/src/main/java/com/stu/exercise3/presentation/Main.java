package com.stu.exercise3.presentation;


import java.util.Scanner;
import com.stu.exercise3.entity.InvalidPhoneNumberLengthException;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<String> validPhones = new ArrayList<>();
        ArrayList<String> invalidPhones = new ArrayList<>();

        System.out.println("Nhập danh sách số điện thoại:");

        String input = scanner.nextLine();
        String[] phones = input.split(",");

        for (String phone : phones)
        {
            phone = phone.trim();

            try
            {
                InvalidPhoneNumberLengthException.validatePhoneNumber(phone);
                validPhones.add(phone);
            }
            catch (InvalidPhoneNumberLengthException e)
            {
                invalidPhones.add(phone + " : " + e.getMessage());
            }
        }

        System.out.println("\nSố điện thoại hợp lệ:");
        validPhones.forEach(System.out::println);

        System.out.println("\nSố điện thoại không hợp lệ:");
        invalidPhones.forEach(System.out::println);

    }
}