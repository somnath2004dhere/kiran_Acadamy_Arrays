package com.tka.jan14;

public class Player {

	
	private int joursyNo;
	private String pName;
	private int runs;
	private int wicket;
	private String  teamName;
	public int getJoursyNo() {
		return joursyNo;
	}
	public void setJoursyNo(int joursyNo) {
		this.joursyNo = joursyNo;
	}
	public String getpName() {
		return pName;
	}
	public void setpName(String pName) {
		this.pName = pName;
	}
	public int getRuns() {
		return runs;
	}
	public void setRuns(int runs) {
		this.runs = runs;
	}
	public int getWicket() {
		return wicket;
	}
	public void setWicket(int wicket) {
		this.wicket = wicket;
	}
	public String getTeamName() {
		return teamName;
	}
	public void setTeamName(String teamName) {
		this.teamName = teamName;
	}
	@Override
	public String toString() {
		return "Player [joursyNo=" + joursyNo + ", pName=" + pName + ", runs=" + runs + ", wicket=" + wicket
				+ ", teamName=" + teamName + "]";
	}
	public Player(int joursyNo, String pName, int runs, int wicket, String teamName) {
		super();
		this.joursyNo = joursyNo;
		this.pName = pName;
		this.runs = runs;
		this.wicket = wicket;
		this.teamName = teamName;
	}
	public Player() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
