package com.tmapi.tendermgmt.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class BiddingModel {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(unique = true)
	private int biddingId;

	private final String projectName = "Metro Phase V 2024";
	private double bidAmount;
	private double yearsToComplete;

	private String dateOfBidding = LocalDate
			.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

	private String status = "pending";

	@ManyToOne
	@JoinColumn(name = "bidderId", nullable = false)
	private UserModel bidderId;

	public BiddingModel() {
		super();
	}

	public BiddingModel(int id, int biddingId, double bidAmount, double yearsToComplete, String dateOfBidding,
			String status, UserModel bidderId) {
		super();
		this.id = id;
		this.biddingId = biddingId;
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

	public UserModel getBidderId() {
		return bidderId;
	}

	public void setBidderId(UserModel bidderId) {
		this.bidderId = bidderId;
	}

	public String getProjectName() {
		return projectName;
	}

	@Override
	public String toString() {
		return "BiddingModel [id=" + id + ", biddingId=" + biddingId + ", projectName=" + projectName + ", bidAmount="
				+ bidAmount + ", yearsToComplete=" + yearsToComplete + ", dateOfBidding=" + dateOfBidding + ", status="
				+ status + ", bidderId=" + bidderId + "]";
	}

}
