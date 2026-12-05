public class LeagueUser {
    private String displayName;

    //For now let's just set a team to have 15 users
    private Player[] team = new Player[15];
    private int teamSize = 0;

    private double LatestFantasyPts;


    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public Player[] getTeam() {
        return team;
    }

    public void setTeam(Player[] team) {
        this.team = team;
    }

    public int getTeamSize() {
        return teamSize;
    }

    public void setTeamSize(int teamSize) {
        this.teamSize = teamSize;
    }

    public double getLatestFantasyPts() {
        return LatestFantasyPts;
    }

    public void setLatestFantasyPts(double LatestFantasyPts) {
        this.LatestFantasyPts = LatestFantasyPts;
    }

    public void addPlayerToTeam(Player player) {
        if (teamSize < 15) {
            team[teamSize] = player;
            teamSize++;
        } else {
            System.out.println("Team is full. Cannot add more players.");
        }
    }

    public void removePlayerFromTeam(int index) {
        if (index >= 0 && index < teamSize) {
            team[index] = team[teamSize - 1]; // Replace with the last player
            teamSize--;
        }
        else {
            System.out.println("Invalid index. Cannot remove player.");
        }
    }

    public void calculateLatestFantasyPts() {
        double totalFantasyPts = 0;
        for (int i = 0; i < teamSize; i++) {
            totalFantasyPts += team[i].getFantasyPts();
        }
        LatestFantasyPts = totalFantasyPts;
    }
}
