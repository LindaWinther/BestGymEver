package sprint2.BestGymEver;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Gym gym = new Gym();
        gym.loadMemberFile("src/sprint2/BestGymEver/Memberfile.txt");
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("\n1) Checka in  2) Visa PT-logg  3) Avsluta  > ");
            String val = sc.nextLine().trim();

            switch (val) {
                case "1" -> {
                    System.out.print("Skriv in namn eller personnummer: ");
                    String input = sc.nextLine();
                    Member m = gym.find(input);
                    gym.printOut(m);

                    if (m != null && gym.isPayingMember(m)) {
                        gym.logVisit(m);
                    }
                }
                case "2" -> {
                    gym.loadPtFile();
                }
                case "3" -> {
                    System.out.print("Avsutar...");
                }
                default -> {
                    System.out.println("Ogiltigt val.");
                }
            }
        }
    }
}
