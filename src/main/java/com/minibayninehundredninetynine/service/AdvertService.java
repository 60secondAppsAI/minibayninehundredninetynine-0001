package com.minibayninehundredninetynine.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.minibayninehundredninetynine.domain.Advert;
import com.minibayninehundredninetynine.dto.AdvertDTO;
import com.minibayninehundredninetynine.dto.AdvertSearchDTO;
import com.minibayninehundredninetynine.dto.AdvertPageDTO;
import com.minibayninehundredninetynine.dto.AdvertConvertCriteriaDTO;
import com.minibayninehundredninetynine.service.GenericService;
import com.minibayninehundredninetynine.dto.common.RequestDTO;
import com.minibayninehundredninetynine.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AdvertService extends GenericService<Advert, Integer> {

	List<Advert> findAll();

	ResultDTO addAdvert(AdvertDTO advertDTO, RequestDTO requestDTO);

	ResultDTO updateAdvert(AdvertDTO advertDTO, RequestDTO requestDTO);

    Page<Advert> getAllAdverts(Pageable pageable);

    Page<Advert> getAllAdverts(Specification<Advert> spec, Pageable pageable);

	ResponseEntity<AdvertPageDTO> getAdverts(AdvertSearchDTO advertSearchDTO);
	
	List<AdvertDTO> convertAdvertsToAdvertDTOs(List<Advert> adverts, AdvertConvertCriteriaDTO convertCriteria);

	AdvertDTO getAdvertDTOById(Integer advertId);



	
}
