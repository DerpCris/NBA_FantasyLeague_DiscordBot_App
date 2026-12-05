public class Test {
    public static void main(String[] args) {
        Matchup matchup = new Matchup();
        LeagueUser user1 = matchup.getUser1();
        LeagueUser user2 = matchup.getUser2();
    }

    public static void displayPlayerStats(Player player) {
        System.out.println("Player Name: " + player.getName());
        System.out.println("Actual Team: " + player.getActualTeam());
        System.out.println("Fantasy Team: " + player.getFantasyTeam());
        System.out.println("Current Points: " + player.getCurrPts());
        System.out.println("Current Assists: " + player.getCurrAssists());
        System.out.println("Current Rebounds: " + player.getCurrRebounds());
        System.out.println("Current Steals: " + player.getCurrSteals());
        System.out.println("Offensive Rebounds: " + player.getOffReb());
        System.out.println("Defensive Rebounds: " + player.getDefReb());
        System.out.println("Turnovers: " + player.getTurnovers());
        System.out.println("Minutes Played: " + player.getMin());
        System.out.println("Three-Point Shots Made: " + player.getThreePtsMade());
        System.out.println("Three-Point Shots Attempted: " + player.getThreePtsAtt());
        System.out.println("Free Throws Made: " + player.getFtMade());
        System.out.println("Free Throws Attempted: " + player.getFtAttempts());
        System.out.println("Fouls Committed: " + player.getFouls());
        System.out.println("Plus/Minus Rating: " + player.getPlusMinus());
        System.out.println("Did Win: " + (player.isDidWin() ? "Yes" : "No"));
        System.out.println("Latest Fantasy Points: " + player.getFantasyPts());
        System.out.println("Season Total Fantasy Points: " + player.getSeasonTotalFantasyPts());
    }

    public static void displayLeagueUserStats(LeagueUser user) {
        System.out.println("Display Name: " + user.getDisplayName());
        System.out.println("Team Size: " + user.getTeamSize());
        System.out.println("Latest Fantasy Points: " + user.getLatestFantasyPts());
        System.out.println("Team Players:");
        Player[] team = user.getTeam();
        for (int i = 0; i < user.getTeamSize(); i++) {
            System.out.println("\tPlayer " + (i + 1) + ":");
            displayPlayerStats(team[i]);
            System.out.println();
        }
    }

}
