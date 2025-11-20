import java.util.Scanner;

public class CoffeeMachine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Кафе Машина ===");
        System.out.println("1 - Еспресо (1.00 лв)");
        System.out.println("2 - Капучино (1.50 лв)");
        System.out.println("3 - Лате (2.00 лв)");
        System.out.print("Изберете кафе: ");
        int choice = sc.nextInt();

        double price = 0;

        if (choice == 1) price = 1.00;
        else if (choice == 2) price = 1.50;
        else if (choice == 3) price = 2.00;
        else {
            System.out.println("Невалиден избор!");
            return;
        }

        System.out.print("Колко захар? (0-5): ");
        int sugar = sc.nextInt();

        if (sugar > 5) {
            System.out.println("Не може да сложите повече от 5 лъжички захар!");
            return;
        }

        if (sugar < 0) {
            System.out.println("Не може отрицателно количество захар!");
            return;
        }

        System.out.print("Пуснете пари: ");
        double money = sc.nextDouble();

        if (money < price) {
            System.out.println("Нямате достатъчно пари!");
            System.out.println("Връщам: " + money + " лв");
            return;
        }

        double change = money - price;

        System.out.println("Приготвям вашето кафе...");
        System.out.println("Кафе със " + sugar + " лъжички захар е готово!");
        System.out.println("Ресто: " + change + " лв");

        sc.close();

    }
}
