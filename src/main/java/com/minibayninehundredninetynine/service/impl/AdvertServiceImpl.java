package com.minibayninehundredninetynine.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.minibayninehundredninetynine.dao.GenericDAO;
import com.minibayninehundredninetynine.service.GenericService;
import com.minibayninehundredninetynine.service.impl.GenericServiceImpl;
import com.minibayninehundredninetynine.dao.AdvertDAO;
import com.minibayninehundredninetynine.domain.Advert;
import com.minibayninehundredninetynine.dto.AdvertDTO;
import com.minibayninehundredninetynine.dto.AdvertSearchDTO;
import com.minibayninehundredninetynine.dto.AdvertPageDTO;
import com.minibayninehundredninetynine.dto.AdvertConvertCriteriaDTO;
import com.minibayninehundredninetynine.dto.common.RequestDTO;
import com.minibayninehundredninetynine.dto.common.ResultDTO;
import com.minibayninehundredninetynine.service.AdvertService;
import com.minibayninehundredninetynine.util.ControllerUtils;


@Service
public class AdvertServiceImpl extends GenericServiceImpl<Advert, Integer> implements AdvertService {

    private final static Logger logger = LoggerFactory.getLogger(AdvertServiceImpl.class);

	@Autowired
	AdvertDAO advertDao;

	

	@Override
	public GenericDAO<Advert, Integer> getDAO() {
		return (GenericDAO<Advert, Integer>) advertDao;
	}
	
	public List<Advert> findAll () {
		List<Advert> adverts = advertDao.findAll();
		
		return adverts;	
		
	}

	public ResultDTO addAdvert(AdvertDTO advertDTO, RequestDTO requestDTO) {

		Advert advert = new Advert();

		advert.setAdvertId(advertDTO.getAdvertId());

		advert.setCreationDate(advertDTO.getCreationDate());

		advert.setEndDate(advertDTO.getEndDate());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		advert = advertDao.save(advert);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Advert> getAllAdverts(Pageable pageable) {
		return advertDao.findAll(pageable);
	}

	public Page<Advert> getAllAdverts(Specification<Advert> spec, Pageable pageable) {
		return advertDao.findAll(spec, pageable);
	}

	public ResponseEntity<AdvertPageDTO> getAdverts(AdvertSearchDTO advertSearchDTO) {
	
			Integer advertId = advertSearchDTO.getAdvertId(); 
 			Date creationDate = advertSearchDTO.getCreationDate();
 			Date endDate = advertSearchDTO.getEndDate();
 			String sortBy = advertSearchDTO.getSortBy();
			String sortOrder = advertSearchDTO.getSortOrder();
			String searchQuery = advertSearchDTO.getSearchQuery();
			Integer page = advertSearchDTO.getPage();
			Integer size = advertSearchDTO.getSize();

	        Specification<Advert> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, advertId, "advertId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, creationDate, "creationDate");
			
			spec = ControllerUtils.andIfNecessary(spec, endDate, "endDate");
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<Advert> adverts = this.getAllAdverts(spec, pageable);
		
		//System.out.println(String.valueOf(adverts.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(adverts.getTotalPages()));
		
		List<Advert> advertsList = adverts.getContent();
		
		AdvertConvertCriteriaDTO convertCriteria = new AdvertConvertCriteriaDTO();
		List<AdvertDTO> advertDTOs = this.convertAdvertsToAdvertDTOs(advertsList,convertCriteria);
		
		AdvertPageDTO advertPageDTO = new AdvertPageDTO();
		advertPageDTO.setAdverts(advertDTOs);
		advertPageDTO.setTotalElements(adverts.getTotalElements());
		return ResponseEntity.ok(advertPageDTO);
	}

	public List<AdvertDTO> convertAdvertsToAdvertDTOs(List<Advert> adverts, AdvertConvertCriteriaDTO convertCriteria) {
		
		List<AdvertDTO> advertDTOs = new ArrayList<AdvertDTO>();
		
		for (Advert advert : adverts) {
			advertDTOs.add(convertAdvertToAdvertDTO(advert,convertCriteria));
		}
		
		return advertDTOs;

	}
	
	public AdvertDTO convertAdvertToAdvertDTO(Advert advert, AdvertConvertCriteriaDTO convertCriteria) {
		
		AdvertDTO advertDTO = new AdvertDTO();

		advertDTO.setAdvertId(advert.getAdvertId());

		advertDTO.setCreationDate(advert.getCreationDate());

		advertDTO.setEndDate(advert.getEndDate());
		
		return advertDTO;
	}

	public ResultDTO updateAdvert(AdvertDTO advertDTO, RequestDTO requestDTO) {
		
		Advert advert = advertDao.getById(advertDTO.getAdvertId());
		
		advert.setAdvertId(ControllerUtils.setValue(advert.getAdvertId(), advertDTO.getAdvertId()));
		
		advert.setCreationDate(ControllerUtils.setValue(advert.getCreationDate(), advertDTO.getCreationDate()));
		
		advert.setEndDate(ControllerUtils.setValue(advert.getEndDate(), advertDTO.getEndDate()));

        advert = advertDao.save(advert);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AdvertDTO getAdvertDTOById(Integer advertId) {
	
		Advert advert = advertDao.getById(advertId);
		
		AdvertConvertCriteriaDTO convertCriteria = new AdvertConvertCriteriaDTO();
		return(this.convertAdvertToAdvertDTO(advert,convertCriteria));
	}

}
