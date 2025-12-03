import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PasswordChecker checker = new PasswordChecker();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите мин. длину пароля: ");

        checker.setMinLength(scanner.nextInt());

        System.out.println();
        System.out.print("Введите макс. допустимое количество повторений символа подряд: ");
        checker.setMaxRepeats(scanner.nextInt());

        while (true) {
            System.out.println();
            System.out.print("Введите пароль или end: ");
            String inputString = scanner.next();
            if (inputString.equals("end")) {
                break;
            }
            if (checker.verify(inputString)) {
                System.out.println("Подходит!");
            } else {
                System.out.println("Не подходит!");
            }
        }
        System.out.println();
        System.out.println("Программа завершена");
    }
}