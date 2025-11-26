import java.util.Scanner;

public class Rickshaw {
    public static void main(String[] args) {

        final double B=50, KM=15, MIN=2, D=0.1, N=0.25;
        Scanner s = new Scanner(System.in);

        System.out.print("D(km) T(min) Local(y/n) Night(y/n): ");
        double dist = s.nextDouble(), time = s.nextDouble();
        s.nextLine();

        boolean isL = s.next().toLowerCase().startsWith("y");
        boolean isN = s.next().toLowerCase().startsWith("y");
        s.close();

        double core = B + (dist * KM) + (time * MIN);
        double disc = isL ? (core * D) : 0;
        double fareAfterDisc = core - disc;
        double nightCharge = isN ? (fareAfterDisc * N) : 0;
        double finalFare = fareAfterDisc + nightCharge;

        System.out.printf("\nCore: Rs.%.2f, Disc: -Rs.%.2f, Night: +Rs.%.2f\n", core, disc, nightCharge);
        System.out.printf("Final Fare: Rs.%.2f\n", finalFare);
    }
}