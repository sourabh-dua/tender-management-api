package com.tmapi.tendermgmt.service;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tmapi.tendermgmt.dto.BiddingResponseDto;
import com.tmapi.tendermgmt.model.BiddingModel;
import com.tmapi.tendermgmt.model.UserModel;
import com.tmapi.tendermgmt.repository.BiddingRepository;
import com.tmapi.tendermgmt.repository.UserRepository;

@Service
public class BiddingService {
	
	@Autowired
	private BiddingRepository biddingRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	public BiddingResponseDto addNewBid(BiddingModel bid, Principal principal) {
		
		String username = principal.getName();
		UserModel bidder = userRepository.findByUsername(username);
		
		biddingRepository.save(bid);
		
		System.out.println(bid);
		
		BiddingResponseDto biddingResponse = new BiddingResponseDto(
				bid.getId(),
				bid.getBiddingId(),
				bid.getProjectName(),
				bid.getBidAmount(),
				bid.getYearsToComplete(), 
				bid.getDateOfBidding(), 
				bid.getStatus(),
				bidder.getId()
		);
		
		return biddingResponse;
	}

	public List<BiddingModel> getBiddingList(int bidAmount) {
		
		List<BiddingModel> biddingList = biddingRepository.findAll();
		List<BiddingModel> requiredBiddingList = new ArrayList<BiddingModel>();
		
		for (BiddingModel bid : biddingList) {
			if (bid.getBidAmount() > bidAmount) {
				requiredBiddingList.add(bid);
			}
		}
		
		return requiredBiddingList;
	}

	public BiddingResponseDto updateBid(int id, BiddingModel biddingModel) {
		
		BiddingModel existingBid = biddingRepository.findById(id).get();
		
		if (existingBid != null) {
			existingBid.setStatus(biddingModel.getStatus());
		}
		
		biddingRepository.save(existingBid);
		
		BiddingResponseDto biddingResponse = new BiddingResponseDto(
				existingBid.getId(),
				existingBid.getBiddingId(),
				existingBid.getProjectName(),
				existingBid.getBidAmount(),
				existingBid.getYearsToComplete(), 
				existingBid.getDateOfBidding(), 
				existingBid.getStatus(),
				existingBid.getId()
		);
		
		return biddingResponse;
	}

	public int deleteBid(int id, Principal principal) {
		
		String authenticatedUser = principal.getName();
		UserModel user = userRepository.findByUsername(authenticatedUser);
		
		BiddingModel bidToBeDeleted = biddingRepository.findById(id).orElse(null);
		
		if (bidToBeDeleted == null) {
			return 0;
		} 
		
		UserModel bidder = bidToBeDeleted.getBidderId();
		
		if (user.getId() == bidder.getId()) {
			biddingRepository.deleteById(id);
			return 1;
		} else {
			return -1;
		}
	}
}
