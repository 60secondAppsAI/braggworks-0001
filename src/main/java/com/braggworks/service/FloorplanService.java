package com.braggworks.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggworks.domain.Floorplan;
import com.braggworks.dto.FloorplanDTO;
import com.braggworks.dto.FloorplanSearchDTO;
import com.braggworks.dto.FloorplanPageDTO;
import com.braggworks.dto.FloorplanConvertCriteriaDTO;
import com.braggworks.service.GenericService;
import com.braggworks.dto.common.RequestDTO;
import com.braggworks.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface FloorplanService extends GenericService<Floorplan, Integer> {

	List<Floorplan> findAll();

	ResultDTO addFloorplan(FloorplanDTO floorplanDTO, RequestDTO requestDTO);

	ResultDTO updateFloorplan(FloorplanDTO floorplanDTO, RequestDTO requestDTO);

    Page<Floorplan> getAllFloorplans(Pageable pageable);

    Page<Floorplan> getAllFloorplans(Specification<Floorplan> spec, Pageable pageable);

	ResponseEntity<FloorplanPageDTO> getFloorplans(FloorplanSearchDTO floorplanSearchDTO);
	
	List<FloorplanDTO> convertFloorplansToFloorplanDTOs(List<Floorplan> floorplans, FloorplanConvertCriteriaDTO convertCriteria);

	FloorplanDTO getFloorplanDTOById(Integer floorplanId);



	
}
