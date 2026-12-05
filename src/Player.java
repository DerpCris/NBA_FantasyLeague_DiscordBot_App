public class Player {
	//General player info
	private String name;
	private String actualTeam;
	private String fantasyTeam;
	private boolean injured;

	//Current / Latest game stats that will affect Fantasy League points
	private int currPts;
	private int currAssists;
	private int currRebounds;
	private int currBlocks;
	private int currSteals;
	private int turnovers;

	//Other box score stats of latest game
	private int min;
	private int fgm; //field goals made
	private int fga; //field goals attempted
	private int threePtsMade;
	private int threePtsAtt;
	private int offReb;
	private int defReb;
	private int ftMade;
	private int ftAttempts;
	private int fouls;
	private int plusMinus;
	private boolean didWin;

	//Latest game Fantasy League points 
	private double fantasyPts;
	//Season total Fantasy League points
	private double seasonTotalFantasyPts;

	//Will make legacy stats for the player in the future, but for now we will just focus on the latest game stats and season total fantasy points

	//Getters and Setters for Stats
	public int getCurrPts() {
		return currPts;
	}

	public void setCurrPts(int currPts) {
		this.currPts = currPts;
	}

	public int getCurrAssists() {
		return currAssists;
	}

	public void setCurrAssists(int currAssists) {
		this.currAssists = currAssists;
	}

	public int getCurrRebounds() {
		return currRebounds;
	}

	public void setCurrRebounds(int currRebounds) {
		this.currRebounds = currRebounds;
	}

	public int getCurrSteals() {
		return currSteals;
	}

	public void setCurrSteals(int currSteals) {
		this.currSteals = currSteals;
	}

	public int getOffReb() {
		return offReb;
	}

	public void setOffReb(int offReb) {
		this.offReb = offReb;
	}

	public int getDefReb() {
		return defReb;
	}

	public void setDefReb(int defReb) {
		this.defReb = defReb;
	}

	public int getTurnovers() {
		return turnovers;
	}

	public void setTurnovers(int turnovers) {
		this.turnovers = turnovers;
	}

	public int getMin() {
		return min;
	}

	public void setMin(int min) {
		this.min = min;
	}

	public int getFgm() {
		return fgm;
	}

	public void setFgm(int fgm) {
		this.fgm = fgm;
	}

	public int getFga() {
		return fga;
	}

	public void setFga(int fga) {
		this.fga = fga;
	}

	public int getThreePtsMade() {
		return threePtsMade;
	}

	public void setThreePtsMade(int threePtsMade) {
		this.threePtsMade = threePtsMade;
	}

	public int getThreePtsAtt() {
		return threePtsAtt;
	}

	public void setThreePtsAtt(int threePtsAtt) {
		this.threePtsAtt = threePtsAtt;
	}

	public int getFtMade() {
		return ftMade;
	}

	public void setFtMade(int ftMade) {
		this.ftMade = ftMade;
	}

	public int getFtAttempts() {
		return ftAttempts;
	}

	public void setFtAttempts(int ftAttempts) {
		this.ftAttempts = ftAttempts;
	}

	public int getFouls() {
		return fouls;
	}

	public void setFouls(int fouls) {
		this.fouls = fouls;
	}

	public int getPlusMinus() {
		return plusMinus;
	}

	public void setPlusMinus(int plusMinus) {
		this.plusMinus = plusMinus;
	}

	public boolean isDidWin() {
		return didWin;
	}

	public void setDidWin(boolean didWin) {
		this.didWin = didWin;
	}

	public double getFantasyPts() {
		return fantasyPts;
	}

	public void setFantasyPts(double fantasyPts) {
		this.fantasyPts = fantasyPts;
	}

	public double getSeasonTotalFantasyPts() {
		return seasonTotalFantasyPts;
	}

	public void setSeasonTotalFantasyPts(double seasonTotalFantasyPts) {
		this.seasonTotalFantasyPts = seasonTotalFantasyPts;
	}

	public int getCurrBlocks() {
		return currBlocks;
	}

	public void setCurrBlocks(int currBlocks) {
		this.currBlocks = currBlocks;
	}

	//Getters and Setters for General Player Info
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getActualTeam() {
		return actualTeam;
	}

	public void setActualTeam(String actualTeam) {
		this.actualTeam = actualTeam;
	}

	public String getFantasyTeam() {
		return fantasyTeam;
	}

	public void setFantasyTeam(String fantasyTeam) {
		this.fantasyTeam = fantasyTeam;
	}

	public boolean isInjured() {
		return injured;
	}

	public void setInjured(boolean injured) {
		this.injured = injured;
	}

	//May chance calculation method 
	public void calculateFantasyPts() {
		// Calculate fantasy points based on the player's stats
		fantasyPts = (currPts * 1) + (currAssists * 1.5) + (currRebounds * 1.2) + (currSteals * 3) + (currBlocks * 3) - (turnovers * 1);
	}

	public void resetLatestStats() {
		currPts = 0;
		currAssists = 0;
		currRebounds = 0;
		currBlocks = 0;
		currSteals = 0;
		turnovers = 0;
		min = 0;
		fgm = 0;
		fga = 0;
		threePtsMade = 0;
		threePtsAtt = 0;
		ftMade = 0;
		ftAttempts = 0;
		fouls = 0;
		plusMinus = 0;
		didWin = false;
		fantasyPts = 0;
	}

}





