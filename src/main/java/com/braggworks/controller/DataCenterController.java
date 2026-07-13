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

import com.braggworks.domain.DataCenter;
import com.braggworks.dto.DataCenterDTO;
import com.braggworks.dto.DataCenterSearchDTO;
import com.braggworks.dto.DataCenterPageDTO;
import com.braggworks.service.DataCenterService;
import com.braggworks.dto.common.RequestDTO;
import com.braggworks.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/dataCenter")
@RestController
public class DataCenterController {

	private final static Logger logger = LoggerFactory.getLogger(DataCenterController.class);

	@Autowired
	DataCenterService dataCenterService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<DataCenter> getAll() {

		List<DataCenter> dataCenters = dataCenterService.findAll();
		
		return dataCenters;	
	}

	@GetMapping(value = "/{dataCenterId}")
	@ResponseBody
	public DataCenterDTO getDataCenter(@PathVariable Integer dataCenterId) {
		
		return (dataCenterService.getDataCenterDTOById(dataCenterId));
	}

 	@RequestMapping(value = "/addDataCenter", method = RequestMethod.POST)
	public ResponseEntity<?> addDataCenter(@RequestBody DataCenterDTO dataCenterDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = dataCenterService.addDataCenter(dataCenterDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/dataCenters")
	public ResponseEntity<DataCenterPageDTO> getDataCenters(DataCenterSearchDTO dataCenterSearchDTO) {
 
		return dataCenterService.getDataCenters(dataCenterSearchDTO);
	}	

	@RequestMapping(value = "/updateDataCenter", method = RequestMethod.POST)
	public ResponseEntity<?> updateDataCenter(@RequestBody DataCenterDTO dataCenterDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = dataCenterService.updateDataCenter(dataCenterDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
