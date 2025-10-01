//import java.util.Scanner;
//import java.util.Random;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        Random random = new Random();
//        int targetNumber = random.nextInt(100) + 1;
//        int guess = 0;
//
//        System.out.println("Я загадал число от 1 до 100. Попробуйте угадать!");
//
//        while (guess != targetNumber) {
//            System.out.print("Введите ваше число: ");
//            if (scanner.hasNextInt()) {
//                guess = scanner.nextInt();
//                if (guess < 1 || guess > 100) {
//                    System.out.println("Пожалуйста, введите число от 1 до 100.");
//                    continue;
//                }
//                if (guess < targetNumber) {
//                    System.out.println("Не верно:)! Мое число больше > твоего");
//                    System.out.print("Какое число я загадал?: ");
//                } else if (guess > targetNumber) {
//                    System.out.println("Не верно:)! Мое число меньше < твоего ");
//                    System.out.print("Какое число я загадал?: ");
//                } else {
//                    System.out.println("Урааа, ты угадал это число!: " + targetNumber);
//                }
//            } else {
//                System.out.println("Пожалуйста, введите корректное число.");
//                scanner.next();
//            }
//        }
//
//        scanner.close();
//    }
//}


import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner gm = new Scanner(System.in);
        System.out.print("Привет, друг! Я загадал число от 1 до 3, найдется ли силёнок угадать?: ");
        String word = gm.nextLine();
        switch (word) {
            case "Нет":
                System.out.print("Ну, что же, тогда заходи в другой раз!");
                break;

            case "Да":
                System.out.print("Да начнется игра, сынок! Какое число я загадал?: ");
                int count = gm.nextInt();
                int a = 1;
                int b = 2;
                int random_number = a + (int) (Math.random() * b);
                for (int i = 1; i < 10; i++) {
                    if (random_number > count) {
                        System.out.println("Не верно:)! Мое число больше > твоего ");
                        System.out.print("Какое число я загадал?: ");
                        int number2 = gm.nextInt();


                    } else if (random_number < count) {
                        System.out.println("Не верно:)! Мое число меньше < твоего ");
                        System.out.print("Какое число я загадал?: ");
                        int number3 = gm.nextInt();

                    } else {
                        System.out.println("Урааа, ты угадал это число!: " + random_number);
                        break;
                    }
                }
        }
    }
}