import java.util.*;
import java.util.function.DoubleSupplier;

/**
 * ამოცანა 27 (კვირა 9): კომპოზიციის მეთოდი.
 *
 * განაწილების ფუნქცია წარმოდგენილია ამოზნექილი კომბინაციის სახით:
 *     F(x) = p1*F1(x) + p2*F2(x) + ... + pn*Fn(x),   pj > 0,   p1 + ... + pn = 1.
 *
 * ალგორითმი:
 *   1) ალბათობებით p1, ..., pn ვირჩევთ ინდექსს J (დისკრეტული შებრუნებული გარდაქმნით);
 *   2) ვაგენერირებთ X-ს F_J განაწილებიდან და ვაბრუნებთ მას.
 *
 *  სრული ალბათობის ფორმულით
 *     P(X <= x) = SUM_j P(X <= x | J=j) * P(J=j) = SUM_j Fj(x) * pj = F(x).
 *

 */
public class Task27 {

    // ფიქსირებული seed: ყოველ გაშვებაზე ერთნაირი შედეგი (გამეორებადობისთვის)
    static final Random RNG = new Random(12345);

    // U(0,1) - თანაბრად განაწილებული შემთხვევითი რიცხვი, ჩაშენებული გენერატორიდან
    static double U() { return RNG.nextDouble(); }

    /**
     * კომპოზიციის მეთოდის ფუნქცია.
     *
     *    ალბათობები p_1..p_n (ჯამი = 1)
     *    gens[j] აბრუნებს ერთ შემთხვევით მნიშვნელობას F_j განაწილებიდან
     */
    static double composition(double[] p, DoubleSupplier[] gens) {
        double u = U();               // ვაგენერირებთ γ ~ U(0,1)
        double cdf = 0.0;             // ალბათობების დაგროვილი (კუმულაციური) ჯამი
        int j = p.length - 1;         // დამრგვალების ცდომილებისგან დაცვა: ნაგულისხმევად ბოლო
        for (int i = 0; i < p.length; i++) {
            cdf += p[i];
            if (u <= cdf) {           // პირველი i, რომლისთვისაც γ <= F(i): ეს არის J
                j = i;
                break;
            }
        }
        return gens[j].getAsDouble(); // ვაგენერირებთ X-ს F_J განაწილებიდან
    }

    // ეკრანზე გამოაქვს ემპირიული და თეორიული მნიშვნელობა შესადარებლად
    static void show(String name, double empirical, double theoretical) {
        System.out.printf("%-34s empirical = %10.4f   theoretical = %10.4f%n", name, empirical, theoretical);
    }

    public static void main(String[] args) {
        final int N = 1_000_000;      // სიმულაციების რაოდენობა

        // დემო: ლაპლასის განაწილება (ლექცია, მაგალითი 3.2): F = 1/2 F1 + 1/2 F2
        // F1(x) = e^x, x <= 0  (უარყოფითი ექსპონენციალური) -> შებრუნებული: x = ln(u)
        DoubleSupplier f1 = () -> Math.log(1.0 - U());
        // F2(x) = 1 - e^(-x), x >= 0 (ჩვეულებრივი ექსპონენციალური) -> x = -ln(1-u)
        DoubleSupplier f2 = () -> -Math.log(1.0 - U());

        double[] p = {0.5, 0.5};                  // ორივე კომპონენტი თანაბარი ალბათობით
        DoubleSupplier[] gens = {f1, f2};

        double m = 0, q = 0;                      // m - X-ების ჯამი, q - X^2-ების ჯამი
        for (int i = 0; i < N; i++) {
            double x = composition(p, gens);
            m += x;
            q += x * x;
        }
        // ლაპლასისთვის თეორიულად: E[X] = 0, E[X^2] = 2
        show("Laplace mean", m / N, 0.0);
        show("Laplace E[X^2]", q / N, 2.0);

        // 5 ნიმუშის გამოტანა
        System.out.print("5 samples:");
        for (int i = 0; i < 5; i++) System.out.printf(" %.4f", composition(p, gens));
        System.out.println();
    }
}
