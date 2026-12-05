public class Matchup {

    private LeagueUser user1;
    private LeagueUser user2;

    //Default matchup is for testing purposes, will be changed in the future to allow for user input and selection of teams
    public Matchup() {
        // Default constructor
        user1 = new LeagueUser();
        user2 = new LeagueUser();

        createDefaultTeam(user1);
        createDefaultTeam(user2);

        testRandomBoxScore(user1, user2);
    }

    public Matchup(LeagueUser user1, LeagueUser user2) {
        this.user1 = user1;
        this.user2 = user2;
    }

    //Getters and Setters
    public LeagueUser getUser1() {
        return user1;
    }

    public void setUser1(LeagueUser user1) {
        this.user1 = user1;
    }

    public LeagueUser getUser2() {
        return user2;
    }

    public void setUser2(LeagueUser user2) {
        this.user2 = user2;
    }

    //Test random matchup methods
    public void createDefaultTeam(LeagueUser user) {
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
    
    public void testRandomBoxScore(LeagueUser user1, LeagueUser user2) {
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

    //Custom methods
    public void updateMatchupPoints() {
        //Note: This method must be called AFTER players' stats have been updated for the latest game, otherwise it will not calculate the correct fantasy points for the matchup
        for (int i = 0; i < user1.getTeamSize(); i++) {
            user1.getTeam()[i].calculateFantasyPts();
        }

        for (int i = 0; i < user2.getTeamSize(); i++) {
            user2.getTeam()[i].calculateFantasyPts();
        }

        user1.calculateLatestFantasyPts();
        user2.calculateLatestFantasyPts();
    }

    public void MatchupResults() {
        double user1Pts = user1.getLatestFantasyPts();
        double user2Pts = user2.getLatestFantasyPts();

        System.out.printf("%s's Team Fantasy Points: %.2f\n", user1.getDisplayName(), user1Pts);
        System.out.printf("%s's Team Fantasy Points: %.2f\n", user2.getDisplayName(), user2Pts);

        if (user1Pts > user2Pts) {
            System.out.printf("%s wins the matchup!\n", user1.getDisplayName());
        } else if (user2Pts > user1Pts) {
            System.out.printf("%s wins the matchup!\n", user2.getDisplayName());
        } else {
            System.out.println("The matchup is a tie!");
        }
    }
}
