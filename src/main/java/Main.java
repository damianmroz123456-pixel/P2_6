import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("Celsjusz\tFahrenheit");
    for (int c = 0; c <= 300; c += 20) {
      double f = (9.0 / 5) * c + 32;
      System.out.printf("%d\t%.1f%n", c, f);
    }
  }
}