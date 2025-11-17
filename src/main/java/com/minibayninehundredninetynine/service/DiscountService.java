package com.minibayninehundredninetynine.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.minibayninehundredninetynine.domain.Discount;
import com.minibayninehundredninetynine.dto.DiscountDTO;
import com.minibayninehundredninetynine.dto.DiscountSearchDTO;
import com.minibayninehundredninetynine.dto.DiscountPageDTO;
import com.minibayninehundredninetynine.dto.DiscountConvertCriteriaDTO;
import com.minibayninehundredninetynine.service.GenericService;
import com.minibayninehundredninetynine.dto.common.RequestDTO;
import com.minibayninehundredninetynine.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface DiscountService extends GenericService<Discount, Integer> {

	List<Discount> findAll();

	ResultDTO addDiscount(DiscountDTO discountDTO, RequestDTO requestDTO);

	ResultDTO updateDiscount(DiscountDTO discountDTO, RequestDTO requestDTO);

    Page<Discount> getAllDiscounts(Pageable pageable);

    Page<Discount> getAllDiscounts(Specification<Discount> spec, Pageable pageable);

	ResponseEntity<DiscountPageDTO> getDiscounts(DiscountSearchDTO discountSearchDTO);
	
	List<DiscountDTO> convertDiscountsToDiscountDTOs(List<Discount> discounts, DiscountConvertCriteriaDTO convertCriteria);

	DiscountDTO getDiscountDTOById(Integer discountId);



	
}
