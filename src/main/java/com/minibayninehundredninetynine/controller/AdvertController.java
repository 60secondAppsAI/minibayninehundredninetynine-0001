package com.minibayninehundredninetynine.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.minibayninehundredninetynine.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.minibayninehundredninetynine.domain.Advert;
import com.minibayninehundredninetynine.dto.AdvertDTO;
import com.minibayninehundredninetynine.dto.AdvertSearchDTO;
import com.minibayninehundredninetynine.dto.AdvertPageDTO;
import com.minibayninehundredninetynine.service.AdvertService;
import com.minibayninehundredninetynine.dto.common.RequestDTO;
import com.minibayninehundredninetynine.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/advert")
@RestController
public class AdvertController {

	private final static Logger logger = LoggerFactory.getLogger(AdvertController.class);

	@Autowired
	AdvertService advertService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Advert> getAll() {

		List<Advert> adverts = advertService.findAll();
		
		return adverts;	
	}

	@GetMapping(value = "/{advertId}")
	@ResponseBody
	public AdvertDTO getAdvert(@PathVariable Integer advertId) {
		
		return (advertService.getAdvertDTOById(advertId));
	}

 	@RequestMapping(value = "/addAdvert", method = RequestMethod.POST)
	public ResponseEntity<?> addAdvert(@RequestBody AdvertDTO advertDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = advertService.addAdvert(advertDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/adverts")
	public ResponseEntity<AdvertPageDTO> getAdverts(AdvertSearchDTO advertSearchDTO) {
 
		return advertService.getAdverts(advertSearchDTO);
	}	

	@RequestMapping(value = "/updateAdvert", method = RequestMethod.POST)
	public ResponseEntity<?> updateAdvert(@RequestBody AdvertDTO advertDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = advertService.updateAdvert(advertDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
