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

import com.braggworks.domain.ActivityEvent;
import com.braggworks.dto.ActivityEventDTO;
import com.braggworks.dto.ActivityEventSearchDTO;
import com.braggworks.dto.ActivityEventPageDTO;
import com.braggworks.service.ActivityEventService;
import com.braggworks.dto.common.RequestDTO;
import com.braggworks.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/activityEvent")
@RestController
public class ActivityEventController {

	private final static Logger logger = LoggerFactory.getLogger(ActivityEventController.class);

	@Autowired
	ActivityEventService activityEventService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<ActivityEvent> getAll() {

		List<ActivityEvent> activityEvents = activityEventService.findAll();
		
		return activityEvents;	
	}

	@GetMapping(value = "/{activityEventId}")
	@ResponseBody
	public ActivityEventDTO getActivityEvent(@PathVariable Integer activityEventId) {
		
		return (activityEventService.getActivityEventDTOById(activityEventId));
	}

 	@RequestMapping(value = "/addActivityEvent", method = RequestMethod.POST)
	public ResponseEntity<?> addActivityEvent(@RequestBody ActivityEventDTO activityEventDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = activityEventService.addActivityEvent(activityEventDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/activityEvents")
	public ResponseEntity<ActivityEventPageDTO> getActivityEvents(ActivityEventSearchDTO activityEventSearchDTO) {
 
		return activityEventService.getActivityEvents(activityEventSearchDTO);
	}	

	@RequestMapping(value = "/updateActivityEvent", method = RequestMethod.POST)
	public ResponseEntity<?> updateActivityEvent(@RequestBody ActivityEventDTO activityEventDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = activityEventService.updateActivityEvent(activityEventDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
