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

import com.minibayninehundredninetynine.domain.Complaint;
import com.minibayninehundredninetynine.dto.ComplaintDTO;
import com.minibayninehundredninetynine.dto.ComplaintSearchDTO;
import com.minibayninehundredninetynine.dto.ComplaintPageDTO;
import com.minibayninehundredninetynine.service.ComplaintService;
import com.minibayninehundredninetynine.dto.common.RequestDTO;
import com.minibayninehundredninetynine.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/complaint")
@RestController
public class ComplaintController {

	private final static Logger logger = LoggerFactory.getLogger(ComplaintController.class);

	@Autowired
	ComplaintService complaintService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Complaint> getAll() {

		List<Complaint> complaints = complaintService.findAll();
		
		return complaints;	
	}

	@GetMapping(value = "/{complaintId}")
	@ResponseBody
	public ComplaintDTO getComplaint(@PathVariable Integer complaintId) {
		
		return (complaintService.getComplaintDTOById(complaintId));
	}

 	@RequestMapping(value = "/addComplaint", method = RequestMethod.POST)
	public ResponseEntity<?> addComplaint(@RequestBody ComplaintDTO complaintDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = complaintService.addComplaint(complaintDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/complaints")
	public ResponseEntity<ComplaintPageDTO> getComplaints(ComplaintSearchDTO complaintSearchDTO) {
 
		return complaintService.getComplaints(complaintSearchDTO);
	}	

	@RequestMapping(value = "/updateComplaint", method = RequestMethod.POST)
	public ResponseEntity<?> updateComplaint(@RequestBody ComplaintDTO complaintDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = complaintService.updateComplaint(complaintDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
