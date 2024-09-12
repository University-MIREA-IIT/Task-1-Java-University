import java.util.Scanner;

public class Main {
    public static void task1() {
        final double ROUBLES_PER_YUAN = 11.91;
        int yuan, digit;
        double roubles;
        String yuan_word;

        Scanner input = new Scanner(System.in);

        System.out.print("Введите сумму в юанях: ");
        yuan = input.nextInt();

        roubles = ROUBLES_PER_YUAN*yuan;

        System.out.print("Сумма в рублях: " + (int)Math.ceil(roubles));
    }

    public static void task2() {
        final double ROUBLES_PER_YUAN = 11.91;
        int yuan, digit;
        double roubles;
        String yuan_word;

        Scanner input = new Scanner(System.in);

        System.out.print("Введите сумму в юанях: ");
        yuan = input.nextInt();

        roubles = ROUBLES_PER_YUAN*yuan;

        digit = yuan%10;

        if (yuan%100 >= 11 && yuan%100 <= 19) {
            yuan_word = "китайских юаней";
        } else if (digit == 1) {
            yuan_word = "китайский юань";
        } else if (digit >= 2 && digit <= 4) {
            yuan_word = "китайских юаня";
        } else {
            yuan_word = "китайских юаней";
        }

        System.out.printf("%d %s в рублях: %d", yuan, yuan_word, (int)Math.ceil(roubles));
    }

    public static void main(String[] args) {
        // task1();
        task2();
    }
}