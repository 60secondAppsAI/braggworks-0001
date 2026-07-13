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

import com.braggworks.domain.TimeSeriesPoint;
import com.braggworks.dto.TimeSeriesPointDTO;
import com.braggworks.dto.TimeSeriesPointSearchDTO;
import com.braggworks.dto.TimeSeriesPointPageDTO;
import com.braggworks.service.TimeSeriesPointService;
import com.braggworks.dto.common.RequestDTO;
import com.braggworks.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/timeSeriesPoint")
@RestController
public class TimeSeriesPointController {

	private final static Logger logger = LoggerFactory.getLogger(TimeSeriesPointController.class);

	@Autowired
	TimeSeriesPointService timeSeriesPointService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<TimeSeriesPoint> getAll() {

		List<TimeSeriesPoint> timeSeriesPoints = timeSeriesPointService.findAll();
		
		return timeSeriesPoints;	
	}

	@GetMapping(value = "/{timeSeriesPointId}")
	@ResponseBody
	public TimeSeriesPointDTO getTimeSeriesPoint(@PathVariable Integer timeSeriesPointId) {
		
		return (timeSeriesPointService.getTimeSeriesPointDTOById(timeSeriesPointId));
	}

 	@RequestMapping(value = "/addTimeSeriesPoint", method = RequestMethod.POST)
	public ResponseEntity<?> addTimeSeriesPoint(@RequestBody TimeSeriesPointDTO timeSeriesPointDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = timeSeriesPointService.addTimeSeriesPoint(timeSeriesPointDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/timeSeriesPoints")
	public ResponseEntity<TimeSeriesPointPageDTO> getTimeSeriesPoints(TimeSeriesPointSearchDTO timeSeriesPointSearchDTO) {
 
		return timeSeriesPointService.getTimeSeriesPoints(timeSeriesPointSearchDTO);
	}	

	@RequestMapping(value = "/updateTimeSeriesPoint", method = RequestMethod.POST)
	public ResponseEntity<?> updateTimeSeriesPoint(@RequestBody TimeSeriesPointDTO timeSeriesPointDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = timeSeriesPointService.updateTimeSeriesPoint(timeSeriesPointDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
