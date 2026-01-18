package com.example;
import javax.swing.JOptionPane;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        double result;
        while (true){
            System.out.println("Welcome to the calculator.");
            System.out.println("Please enter your first number.");
            double num1 = reader.nextDouble();
            System.out.println("Please enter your second number.");
            double num2 = reader.nextDouble();
            System.out.println("Please enter the operator. Supported ones: +,-,*,/,%");
            char op = reader.next().charAt(0);

            switch (op){
                case '+':
                    result = num1+num2;
                    System.out.println(result);
                    break;
                case '-':
                    result = num1-num2;
                    System.out.println(result);
                    break;
                case '*':
                    result = num1*num2;
                    System.out.println(result);
                    break;
                case '/':
                    if (num2 == 0){
                        System.out.println("Cannot divide by zero.");
                        break;
                    }
                    result = num1/num2;
                    System.out.println(result);
                    break;

                case '%':
                    if (num2 == 0){
                        System.out.println("Cannot modulo by zero.");
                        break;
                    }

                    result = num1%num2;
                    System.out.println(result);
                    break;

                default:
                    System.out.println("Please enter an available operator.");
            }
            System.out.println("Would you like to use the calculator again?");
            System.out.println("Y/N");
            char question = reader.next().toLowerCase().charAt(0);

            switch (question){
                case 'n':
                    System.out.println("Leaving the calculator.");
                    break;
                case 'y':
                    continue;
                default:
                    System.out.println("Please enter a valid answer");
                    continue;
            }
        break;
        }
       }
    }
