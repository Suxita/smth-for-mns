import java.util.*;

/**
 * ამოცანა 33 (კვირა 11): პუასონის სტაციონარული პროცესის ტრაექტორიის გენერაცია.
 *
 * პუასონის პროცესი ინტენსივობით lambda > 0 აღწერს ხდომილებებს
 * (მაგალითად, მოთხოვნების შემოსვლას მასობრივი მომსახურეობის სისტემაში).
 * მეზობელ ხდომილებებს შორის დროის ინტერვალები Ai = ti - t(i-1)
 * დამოუკიდებელია და ექსპონენციალურად არის განაწილებული lambda პარამეტრით.
 *
 * ალგორითმი:
 *   t0 = 0;
 *   ყოველი i = 1, 2, ..., n-ისთვის:
 *       1) ვაგენერირებთ γ ~ U(0,1);
 *       2) Ai = -(1/lambda) * ln(γ)      (ექსპონენციალური ინტერვალი);
 *       3) ti = t(i-1) + Ai              (დაგროვილი ჯამი).
 *
 * ანუ ტრაექტორია არის ექსპონენციალური სიდიდეების ნაწილობრივი ჯამების მიმდევრობა.
 *
 */
public class Task33 {

    // ფიქსირებული seed: ყოველ გაშვებაზე ერთნაირი შედეგი (გამეორებადობისთვის)
    static final Random RNG = new Random(12345);

    // U(0,1) - თანაბრად განაწილებული შემთხვევითი რიცხვი, ჩაშენებული გენერატორიდან
    static double U() { return RNG.nextDouble(); }

    /**
     * პუასონის პროცესის ტრაექტორიის გენერაცია.
     *
     * @param lambda პროცესის ინტენსივობა
     * @param n      ხდომილებების რაოდენობა
     * @return მასივი t[0..n], სადაც t[0] = 0
     */
    static double[] poissonProcess(double lambda, int n) {
        double[] t = new double[n + 1];
        t[0] = 0.0;                                      // t0 = 0
        for (int i = 1; i <= n; i++) {
            double a = -Math.log(1.0 - U()) / lambda;    // ექსპონენციალური ინტერვალი Ai
            t[i] = t[i - 1] + a;                         // ti = t(i-1) + Ai
        }
        return t;
    }

    // ეკრანზე გამოაქვს ემპირიული და თეორიული მნიშვნელობა შესადარებლად
    static void show(String name, double empirical, double theoretical) {
        System.out.printf("%-34s empirical = %10.4f   theoretical = %10.4f%n", name, empirical, theoretical);
    }

    public static void main(String[] args) {
        final int N = 1_000_000;         // ხდომილებების რაოდენობა შემოწმებისთვის
        final double lambda = 2.0;       // ინტენსივობა

        double[] t = poissonProcess(lambda, N);
        // საშუალო ინტერვალი = ბოლო მომენტი / N, თეორიულად 1/lambda = 0.5
        show("mean gap = 1/lambda", t[N] / N, 1 / lambda);

        // პირველი 7 ხდომილების დროის მომენტები
        System.out.println("First points: " + Arrays.toString(poissonProcess(lambda, 7)));
    }
}
