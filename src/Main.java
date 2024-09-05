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
        if (digit == 1 && yuan != 11) {
            yuan_word = "юань";
        } else if (digit >= 2 && yuan <= 4 && (yuan < 12 || yuan > 14)) {
            yuan_word = "юаня";
        } else {
            yuan_word = "юаней";
        }

        System.out.printf("%d %s в рублях: %.2f", yuan, yuan_word, roubles);
    }
}