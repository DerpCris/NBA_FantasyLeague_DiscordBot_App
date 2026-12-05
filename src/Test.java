public class Test {
    public static void main(String[] args) {
        LeagueUser player1 = new LeagueUser();
        LeagueUser player2 = new LeagueUser();

        createDefaultTeam(player1);
        createDefaultTeam(player2); 
        
        player1.getTeam()[0].setCurrPts(25);
        player1.getTeam()[0].setCurrBlocks(3);
        player1.getTeam()[0].setCurrAssists(5);
        player1.getTeam()[0].calculateFantasyPts();
        player2.getTeam()[0].setCurrPts(25);
        player2.getTeam()[0].setCurrBlocks(3);
        player2.getTeam()[0].setCurrAssists(5);
        player2.getTeam()[0].calculateFantasyPts();

        player1.calculateLatestFantasyPts();
        player2.calculateLatestFantasyPts();

        System.out.printf("Player 1 Latest Fantasy Points: %.2f\n", player1.getLatestFantasyPts());
        System.out.printf("Player 2 Latest Fantasy Points: %.2f\n", player2.getLatestFantasyPts());
        //testRandomBoxScore(player1, player2);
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

    public static void createDefaultTeam(LeagueUser user) {
        Player[] defaultTeam = new Player[15];
        for (int i = 0; i < 15; i++) {
            defaultTeam[i] = new Player();
            defaultTeam[i].setName("Bot #" + (i + 1));
            defaultTeam[i].setActualTeam("NA Team" + (i + 1));
            defaultTeam[i].setFantasyTeam("NA Fantasy Team" + (i + 1));
            // Set other player attributes as needed
        }
        user.setTeam(defaultTeam);
        user.setTeamSize(15);
    }
    
    public static void testRandomBoxScore(LeagueUser user1, LeagueUser user2) {
        // Create random box scores for players in user1's team
        Player[] team1 = user1.getTeam();
        for (int i = 0; i < user1.getTeamSize(); i++) {
            team1[i].setCurrPts((int) (Math.random() * 30));
            team1[i].setCurrAssists((int) (Math.random() * 10));
            team1[i].setCurrRebounds((int) (Math.random() * 15));
            team1[i].setCurrSteals((int) (Math.random() * 5));
            team1[i].setCurrBlocks((int) (Math.random() * 5));
            team1[i].setOffReb((int) (Math.random() * 5));
            team1[i].setDefReb((int) (Math.random() * 10));
            team1[i].setTurnovers((int) (Math.random() * 5));
            team1[i].setMin((int) (Math.random() * 48));
            team1[i].setThreePtsMade((int) (Math.random() * 10));
            team1[i].setThreePtsAtt((int) (Math.random() * 15));
            team1[i].setFtMade((int) (Math.random() * 10));
            team1[i].setFtAttempts((int) (Math.random() * 12));
            team1[i].setFouls((int) (Math.random() * 6));
            team1[i].setPlusMinus((int) (Math.random() * 20 - 10)); // Random value between -10 and +10
            team1[i].setDidWin(Math.random() < 0.5); // Randomly set win/loss
            team1[i].calculateFantasyPts(); // Calculate fantasy points based on the random stats
        }

        user1.calculateLatestFantasyPts(); // Calculate the latest fantasy points for user1

        // Create random box scores for players in user2's team
        Player[] team2 = user2.getTeam();
        for (int i = 0; i < user2.getTeamSize(); i++) {
            team2[i].setCurrPts((int) (Math.random() * 30));
            team2[i].setCurrAssists((int) (Math.random() * 10));
            team2[i].setCurrRebounds((int) (Math.random() * 15));
            team2[i].setCurrSteals((int) (Math.random() * 5));
            team2[i].setCurrBlocks((int) (Math.random() * 5));
            team2[i].setOffReb((int) (Math.random() * 5));
            team2[i].setDefReb((int) (Math.random() * 10));
            team2[i].setTurnovers((int) (Math.random() * 5));
            team2[i].setMin((int) (Math.random() * 48));
            team2[i].setThreePtsMade((int) (Math.random() * 10));
            team2[i].setThreePtsAtt((int) (Math.random() * 15));
            team2[i].setFtMade((int) (Math.random() * 10));
            team2[i].setFtAttempts((int) (Math.random() * 12));
            team2[i].setFouls((int) (Math.random() * 6));
            team2[i].setPlusMinus((int) (Math.random() * 20 - 10)); // Random value between -10 and +10
            team2[i].setDidWin(Math.random() < 0.5); // Randomly set win/loss
            team2[i].calculateFantasyPts(); // Calculate fantasy points based on the random stats
        }

        user2.calculateLatestFantasyPts(); // Calculate the latest fantasy points for user2

        System.out.printf("User 1 Latest Fantasy Points: %.2f\n", user1.getLatestFantasyPts());
        System.out.printf("User 2 Latest Fantasy Points: %.2f\n", user2.getLatestFantasyPts());
    }

}
