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

import com.braggworks.domain.MaintenanceWorkOrder;
import com.braggworks.dto.MaintenanceWorkOrderDTO;
import com.braggworks.dto.MaintenanceWorkOrderSearchDTO;
import com.braggworks.dto.MaintenanceWorkOrderPageDTO;
import com.braggworks.service.MaintenanceWorkOrderService;
import com.braggworks.dto.common.RequestDTO;
import com.braggworks.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/maintenanceWorkOrder")
@RestController
public class MaintenanceWorkOrderController {

	private final static Logger logger = LoggerFactory.getLogger(MaintenanceWorkOrderController.class);

	@Autowired
	MaintenanceWorkOrderService maintenanceWorkOrderService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<MaintenanceWorkOrder> getAll() {

		List<MaintenanceWorkOrder> maintenanceWorkOrders = maintenanceWorkOrderService.findAll();
		
		return maintenanceWorkOrders;	
	}

	@GetMapping(value = "/{maintenanceWorkOrderId}")
	@ResponseBody
	public MaintenanceWorkOrderDTO getMaintenanceWorkOrder(@PathVariable Integer maintenanceWorkOrderId) {
		
		return (maintenanceWorkOrderService.getMaintenanceWorkOrderDTOById(maintenanceWorkOrderId));
	}

 	@RequestMapping(value = "/addMaintenanceWorkOrder", method = RequestMethod.POST)
	public ResponseEntity<?> addMaintenanceWorkOrder(@RequestBody MaintenanceWorkOrderDTO maintenanceWorkOrderDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = maintenanceWorkOrderService.addMaintenanceWorkOrder(maintenanceWorkOrderDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/maintenanceWorkOrders")
	public ResponseEntity<MaintenanceWorkOrderPageDTO> getMaintenanceWorkOrders(MaintenanceWorkOrderSearchDTO maintenanceWorkOrderSearchDTO) {
 
		return maintenanceWorkOrderService.getMaintenanceWorkOrders(maintenanceWorkOrderSearchDTO);
	}	

	@RequestMapping(value = "/updateMaintenanceWorkOrder", method = RequestMethod.POST)
	public ResponseEntity<?> updateMaintenanceWorkOrder(@RequestBody MaintenanceWorkOrderDTO maintenanceWorkOrderDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = maintenanceWorkOrderService.updateMaintenanceWorkOrder(maintenanceWorkOrderDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
