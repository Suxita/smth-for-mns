import java.util.*;
import java.util.function.DoubleSupplier;

/**
 * ამოცანა 28 (კვირა 10): ნახვევის მეთოდი.
 *
 * X = Y1 + Y2 + ... + Ym, სადაც Yj დამოუკიდებელი და ერთნაირად განაწილებული
 * შემთხვევითი სიდიდეებია (განაწილების ფუნქცია G), ხოლო X-ის განაწილების ფუნქცია F-ია.
 *
 * ალგორითმი:
 *   1) m-ჯერ ვაგენერირებთ დამოუკიდებელ Y1, ..., Ym მნიშვნელობებს G განაწილებიდან;
 *   2) ვაბრუნებთ ჯამს X = Y1 + ... + Ym.
 *
 * განსხვავება კომპოზიციისგან: კომპოზიციაში ვირჩევთ ერთ განაწილებას და ვაგენერირებთ მხოლოდ მისგან;
 * ნახვევში ვაგენერირებთ ყველა შესაკრებს და ვკრებთ.
 *

 */
public class Task28 {

    // ფიქსირებული seed: ყოველ გაშვებაზე ერთნაირი შედეგი (გამეორებადობისთვის)
    static final Random RNG = new Random(12345);

    // U(0,1) - თანაბრად განაწილებული შემთხვევითი რიცხვი, ჩაშენებული გენერატორიდან
    static double U() { return RNG.nextDouble(); }

    /**
     * ნახვევის მეთოდის ფუნქცია.
     *
     * @param m შესაკრებების რაოდენობა
     * @param g აბრუნებს ერთ შემთხვევით მნიშვნელობას G განაწილებიდან
     */
    static double convolution(int m, DoubleSupplier g) {
        double x = 0.0;                 // ჯამი ნულიდან იწყება
        for (int j = 0; j < m; j++) {
            x += g.getAsDouble();       // ვამატებთ ახალ დამოუკიდებელ Yj-ს
        }
        return x;
    }

    // ეკრანზე გამოაქვს ემპირიული და თეორიული მნიშვნელობა შესადარებლად
    static void show(String name, double empirical, double theoretical) {
        System.out.printf("%-34s empirical = %10.4f   theoretical = %10.4f%n", name, empirical, theoretical);
    }

    public static void main(String[] args) {
        final int N = 1_000_000;        // სიმულაციების რაოდენობა

        // დემო: ერლანგის განაწილება (m=5, lambda=2) = 5 ცალი Exp(2)-ის ჯამი.
        // Exp(2) გენერირდება შებრუნებული გარდაქმნით: y = -ln(1-u)/lambda
        DoubleSupplier exp2 = () -> -Math.log(1.0 - U()) / 2.0;

        double sum = 0;
        for (int i = 0; i < N; i++) {
            sum += convolution(5, exp2);
        }
        // ერლანგის თეორიული საშუალო: m / lambda = 5 / 2 = 2.5
        show("Erlang(5,2) mean", sum / N, 2.5);

        // 5 ნიმუშის გამოტანა
        System.out.print("5 samples:");
        for (int i = 0; i < 5; i++) System.out.printf(" %.4f", convolution(5, exp2));
        System.out.println();
    }
}
