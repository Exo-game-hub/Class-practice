public class Scoreboard {
    private String team1;
    private String team2;
    private int team1Score;
    private int team2Score;
    private boolean team1Active;

    public Scoreboard(String initTeam1, String initTeam2) {
        team1 = initTeam1;
        team2 = initTeam2;
        team1Active = true;
    }

    public void recordPlay(int points) {
        if (points > 0) {
            if (team1Active) {
                team1Score += points;
            } else {
                team2Score += points;
            }
        } else {
            team1Active = !team1Active;
        }
    }
    public String getScore(){
        String Activeteam = "";
        if (team1Active == true){
            Activeteam = team1;
        }
        else{
            Activeteam = team2;
        }
        return "team1score -"+"team2score-"+Activeteam;
    }

    public static void main(String[] args) {
        
        Scoreboard test = new Scoreboard("Arsenal", "Real Madrid");
        test.recordPlay(0);
        System.out.println(test.getScore());


    }
}