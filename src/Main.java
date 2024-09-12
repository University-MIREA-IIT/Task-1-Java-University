import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        final double ROUBLES_PER_YUAN = 11.91;
        int yuan, digit;
        double roubles;
        String yuan_word;

        Scanner input = new Scanner(System.in);

        System.out.print("Введите сумму в юанях: ");
        yuan = input.nextInt();

        roubles = ROUBLES_PER_YUAN*yuan;

        digit = yuan%10;

        if (yuan >= 11 && yuan <= 14) {
            yuan_word = "китайских юаней";
        } else if (digit == 1) {
            yuan_word = "китайский юань";
        } else if (digit >= 2 && digit <= 4) {
            yuan_word = "китайских юаня";
        } else {
            yuan_word = "китайских юаней";
        }

        System.out.printf("%d %s в рублях: %.2f", yuan, yuan_word, roubles);
    }
}