package com.minibayninehundredninetynine.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.minibayninehundredninetynine.domain.Complaint;
import com.minibayninehundredninetynine.dto.ComplaintDTO;
import com.minibayninehundredninetynine.dto.ComplaintSearchDTO;
import com.minibayninehundredninetynine.dto.ComplaintPageDTO;
import com.minibayninehundredninetynine.dto.ComplaintConvertCriteriaDTO;
import com.minibayninehundredninetynine.service.GenericService;
import com.minibayninehundredninetynine.dto.common.RequestDTO;
import com.minibayninehundredninetynine.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ComplaintService extends GenericService<Complaint, Integer> {

	List<Complaint> findAll();

	ResultDTO addComplaint(ComplaintDTO complaintDTO, RequestDTO requestDTO);

	ResultDTO updateComplaint(ComplaintDTO complaintDTO, RequestDTO requestDTO);

    Page<Complaint> getAllComplaints(Pageable pageable);

    Page<Complaint> getAllComplaints(Specification<Complaint> spec, Pageable pageable);

	ResponseEntity<ComplaintPageDTO> getComplaints(ComplaintSearchDTO complaintSearchDTO);
	
	List<ComplaintDTO> convertComplaintsToComplaintDTOs(List<Complaint> complaints, ComplaintConvertCriteriaDTO convertCriteria);

	ComplaintDTO getComplaintDTOById(Integer complaintId);



	
}
