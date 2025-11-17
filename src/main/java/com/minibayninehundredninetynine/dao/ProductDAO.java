package com.minibayninehundredninetynine.dao;

import java.util.List;
import java.util.Date;

import com.minibayninehundredninetynine.dao.GenericDAO;
import com.minibayninehundredninetynine.domain.Product;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface ProductDAO extends GenericDAO<Product, Integer> {
  
	List<Product> findAll();
	


}

