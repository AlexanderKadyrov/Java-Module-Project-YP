import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static final int MAX_RACERS = 3;
    private static final int MIN_SPEED_AUTO = 0;
    private static final int MAX_SPEED_AUTO = 250;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Auto> list = new ArrayList<>();
        Race race = new Race();

        while (list.size() < MAX_RACERS) {
            int autoNumber = list.size() + 1;

            String autoName = getAutoName(autoNumber, scanner);
            int autoSpeed = getValidAutoSpeed(autoNumber, scanner);

            Auto auto = new Auto(autoName, autoSpeed);
            list.add(auto);
        }

        scanner.close();

        for (Auto auto : list) {
            race.checkNewLeader(auto);
        }

        log(String.format("— Самая быстрая машина: %s", race.leaderName));
    }

    private static void log(String message) {
        System.out.println(message);
    }

    private static String getAutoName(int autoNumber, Scanner scanner) {
        log(String.format("— Введите название машины №%d:", autoNumber));
        String autoName = scanner.next();
        return autoName;
    }

    private static int getValidAutoSpeed(int autoNumber, Scanner scanner) {
        log(String.format("— Введите скорость машины №%d:", autoNumber));
        if (scanner.hasNextInt()) {
            int autoSpeed = scanner.nextInt();
            if (autoSpeed >= MIN_SPEED_AUTO && autoSpeed <= MAX_SPEED_AUTO) {
                return autoSpeed;
            }
        }
        log("— Неправильная скорость");
        scanner.next();
        return getValidAutoSpeed(autoNumber, scanner);
    }
}