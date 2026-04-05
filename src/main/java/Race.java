public class Race {

    private static final int RACE_TIME = 24;

    String leaderName = "";
    int leaderDistance = 0;

    void checkNewLeader(Auto auto) {
        int distance = RACE_TIME * auto.speed;
        if (distance > leaderDistance) {
            leaderDistance = distance;
            leaderName = auto.name;
        }
    }
}