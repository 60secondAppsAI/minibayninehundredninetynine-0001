package com.minibayninehundredninetynine.dao;

import java.util.List;
import java.util.Date;

import com.minibayninehundredninetynine.dao.GenericDAO;
import com.minibayninehundredninetynine.domain.Auction;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface AuctionDAO extends GenericDAO<Auction, Integer> {
  
	List<Auction> findAll();
	


}

