package com.tmapi.tendermgmt.dto;

public class BiddingResponseDto {

	private int id;
	private int biddingId;
	private String projectName;
	private double bidAmount;
	private double yearsToComplete;
	private String dateOfBidding;
	private String status;
	private int bidderId;

	public BiddingResponseDto(int id, int biddingId, String projectName, double bidAmount, double yearsToComplete,
			String dateOfBidding, String status, int bidderId) {
		super();
		this.id = id;
		this.biddingId = biddingId;
		this.projectName = projectName;
		this.bidAmount = bidAmount;
		this.yearsToComplete = yearsToComplete;
		this.dateOfBidding = dateOfBidding;
		this.status = status;
		this.bidderId = bidderId;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getBiddingId() {
		return biddingId;
	}

	public void setBiddingId(int biddingId) {
		this.biddingId = biddingId;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public double getBidAmount() {
		return bidAmount;
	}

	public void setBidAmount(double bidAmount) {
		this.bidAmount = bidAmount;
	}

	public double getYearsToComplete() {
		return yearsToComplete;
	}

	public void setYearsToComplete(double yearsToComplete) {
		this.yearsToComplete = yearsToComplete;
	}

	public String getDateOfBidding() {
		return dateOfBidding;
	}

	public void setDateOfBidding(String dateOfBidding) {
		this.dateOfBidding = dateOfBidding;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getBidderId() {
		return bidderId;
	}

	public void setBidderId(int bidderId) {
		this.bidderId = bidderId;
	}

}
