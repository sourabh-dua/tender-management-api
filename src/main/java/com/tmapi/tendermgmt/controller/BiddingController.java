package com.tmapi.tendermgmt.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tmapi.tendermgmt.dto.BiddingResponseDto;
import com.tmapi.tendermgmt.model.BiddingModel;
import com.tmapi.tendermgmt.service.BiddingService;

@RestController
public class BiddingController {
	
	@Autowired
	private BiddingService biddingService;
	
	@PreAuthorize("hasAuthority('BIDDER')")
	@PostMapping("/bidding/add")
	public ResponseEntity<BiddingResponseDto> addNewBid(@Validated @RequestBody BiddingModel bid,
			Principal principal) {
		try {
			BiddingResponseDto addedBid = biddingService.addNewBid(bid, principal);
			return new ResponseEntity<BiddingResponseDto>(addedBid, HttpStatus.CREATED);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
	}
	
	@PreAuthorize("hasAnyAuthority('BIDDER', 'APPROVER')")
	@GetMapping("/bidding/list")
	public ResponseEntity<Object> getBidding(@RequestParam int bidAmount) {
		List<BiddingModel> biddingList = biddingService.getBiddingList(bidAmount);
		if (biddingList.isEmpty()) {
			return new ResponseEntity<Object>("no data available", HttpStatus.BAD_REQUEST);
		}
		return ResponseEntity.ok(biddingList);
	}
	
	@PreAuthorize("hasAuthority('APPROVER')")
	@PatchMapping("/bidding/update/{id}")
	public ResponseEntity<BiddingResponseDto> updateBidding(@PathVariable int id,
			@RequestBody BiddingModel biddingModel) {
		try {
			BiddingResponseDto updatedBid = biddingService.updateBid(id, biddingModel);
			return new ResponseEntity<BiddingResponseDto>(updatedBid, HttpStatus.OK);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
	}
	
	@PreAuthorize("hasAnyAuthority('BIDDER', 'APPROVER')")
	@DeleteMapping("/bidding/delete/{id}")
	public ResponseEntity<String> deleteBidding(@PathVariable int id, Principal principal) {
		int flag = biddingService.deleteBid(id, principal);
		if (flag == 1) {
			return new ResponseEntity<String>("deleted successfully", HttpStatus.NO_CONTENT);
		} else if (flag == 0) {
			return new ResponseEntity<String>("not found", HttpStatus.BAD_REQUEST);
		} else {
			return new ResponseEntity<String>("you don't have permission", HttpStatus.FORBIDDEN);
		}
	}
}
