package com.braggworks.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.braggworks.util.Util;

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

import com.braggworks.domain.Floorplan;
import com.braggworks.dto.FloorplanDTO;
import com.braggworks.dto.FloorplanSearchDTO;
import com.braggworks.dto.FloorplanPageDTO;
import com.braggworks.service.FloorplanService;
import com.braggworks.dto.common.RequestDTO;
import com.braggworks.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/floorplan")
@RestController
public class FloorplanController {

	private final static Logger logger = LoggerFactory.getLogger(FloorplanController.class);

	@Autowired
	FloorplanService floorplanService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Floorplan> getAll() {

		List<Floorplan> floorplans = floorplanService.findAll();
		
		return floorplans;	
	}

	@GetMapping(value = "/{floorplanId}")
	@ResponseBody
	public FloorplanDTO getFloorplan(@PathVariable Integer floorplanId) {
		
		return (floorplanService.getFloorplanDTOById(floorplanId));
	}

 	@RequestMapping(value = "/addFloorplan", method = RequestMethod.POST)
	public ResponseEntity<?> addFloorplan(@RequestBody FloorplanDTO floorplanDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = floorplanService.addFloorplan(floorplanDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/floorplans")
	public ResponseEntity<FloorplanPageDTO> getFloorplans(FloorplanSearchDTO floorplanSearchDTO) {
 
		return floorplanService.getFloorplans(floorplanSearchDTO);
	}	

	@RequestMapping(value = "/updateFloorplan", method = RequestMethod.POST)
	public ResponseEntity<?> updateFloorplan(@RequestBody FloorplanDTO floorplanDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = floorplanService.updateFloorplan(floorplanDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
