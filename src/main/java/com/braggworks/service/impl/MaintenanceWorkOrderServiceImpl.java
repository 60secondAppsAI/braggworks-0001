package com.braggworks.service.impl;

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
import com.braggworks.dao.GenericDAO;
import com.braggworks.service.GenericService;
import com.braggworks.service.impl.GenericServiceImpl;
import com.braggworks.dao.MaintenanceWorkOrderDAO;
import com.braggworks.domain.MaintenanceWorkOrder;
import com.braggworks.dto.MaintenanceWorkOrderDTO;
import com.braggworks.dto.MaintenanceWorkOrderSearchDTO;
import com.braggworks.dto.MaintenanceWorkOrderPageDTO;
import com.braggworks.dto.MaintenanceWorkOrderConvertCriteriaDTO;
import com.braggworks.dto.common.RequestDTO;
import com.braggworks.dto.common.ResultDTO;
import com.braggworks.service.MaintenanceWorkOrderService;
import com.braggworks.util.ControllerUtils;


@Service
public class MaintenanceWorkOrderServiceImpl extends GenericServiceImpl<MaintenanceWorkOrder, Integer> implements MaintenanceWorkOrderService {

    private final static Logger logger = LoggerFactory.getLogger(MaintenanceWorkOrderServiceImpl.class);

	@Autowired
	MaintenanceWorkOrderDAO maintenanceWorkOrderDao;

	

	@Override
	public GenericDAO<MaintenanceWorkOrder, Integer> getDAO() {
		return (GenericDAO<MaintenanceWorkOrder, Integer>) maintenanceWorkOrderDao;
	}
	
	public List<MaintenanceWorkOrder> findAll () {
		List<MaintenanceWorkOrder> maintenanceWorkOrders = maintenanceWorkOrderDao.findAll();
		
		return maintenanceWorkOrders;	
		
	}

	public ResultDTO addMaintenanceWorkOrder(MaintenanceWorkOrderDTO maintenanceWorkOrderDTO, RequestDTO requestDTO) {

		MaintenanceWorkOrder maintenanceWorkOrder = new MaintenanceWorkOrder();

		maintenanceWorkOrder.setMaintenanceWorkOrderId(maintenanceWorkOrderDTO.getMaintenanceWorkOrderId());

		maintenanceWorkOrder.setScheduledDate(maintenanceWorkOrderDTO.getScheduledDate());

		maintenanceWorkOrder.setCompletionDate(maintenanceWorkOrderDTO.getCompletionDate());

		maintenanceWorkOrder.setTechnicianName(maintenanceWorkOrderDTO.getTechnicianName());

		maintenanceWorkOrder.setPriority(maintenanceWorkOrderDTO.getPriority());

		maintenanceWorkOrder.setStatus(maintenanceWorkOrderDTO.getStatus());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		maintenanceWorkOrder = maintenanceWorkOrderDao.save(maintenanceWorkOrder);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<MaintenanceWorkOrder> getAllMaintenanceWorkOrders(Pageable pageable) {
		return maintenanceWorkOrderDao.findAll(pageable);
	}

	public Page<MaintenanceWorkOrder> getAllMaintenanceWorkOrders(Specification<MaintenanceWorkOrder> spec, Pageable pageable) {
		return maintenanceWorkOrderDao.findAll(spec, pageable);
	}

	public ResponseEntity<MaintenanceWorkOrderPageDTO> getMaintenanceWorkOrders(MaintenanceWorkOrderSearchDTO maintenanceWorkOrderSearchDTO) {
	
			Integer maintenanceWorkOrderId = maintenanceWorkOrderSearchDTO.getMaintenanceWorkOrderId(); 
 			Date scheduledDate = maintenanceWorkOrderSearchDTO.getScheduledDate();
 			Date completionDate = maintenanceWorkOrderSearchDTO.getCompletionDate();
 			String technicianName = maintenanceWorkOrderSearchDTO.getTechnicianName(); 
 			String priority = maintenanceWorkOrderSearchDTO.getPriority(); 
 			String status = maintenanceWorkOrderSearchDTO.getStatus(); 
 			String sortBy = maintenanceWorkOrderSearchDTO.getSortBy();
			String sortOrder = maintenanceWorkOrderSearchDTO.getSortOrder();
			String searchQuery = maintenanceWorkOrderSearchDTO.getSearchQuery();
			Integer page = maintenanceWorkOrderSearchDTO.getPage();
			Integer size = maintenanceWorkOrderSearchDTO.getSize();

	        Specification<MaintenanceWorkOrder> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, maintenanceWorkOrderId, "maintenanceWorkOrderId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, scheduledDate, "scheduledDate");
			
			spec = ControllerUtils.andIfNecessary(spec, completionDate, "completionDate");
			
			spec = ControllerUtils.andIfNecessary(spec, technicianName, "technicianName"); 
			
			spec = ControllerUtils.andIfNecessary(spec, priority, "priority"); 
			
			spec = ControllerUtils.andIfNecessary(spec, status, "status"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("technicianName")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("priority")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("status")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<MaintenanceWorkOrder> maintenanceWorkOrders = this.getAllMaintenanceWorkOrders(spec, pageable);
		
		//System.out.println(String.valueOf(maintenanceWorkOrders.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(maintenanceWorkOrders.getTotalPages()));
		
		List<MaintenanceWorkOrder> maintenanceWorkOrdersList = maintenanceWorkOrders.getContent();
		
		MaintenanceWorkOrderConvertCriteriaDTO convertCriteria = new MaintenanceWorkOrderConvertCriteriaDTO();
		List<MaintenanceWorkOrderDTO> maintenanceWorkOrderDTOs = this.convertMaintenanceWorkOrdersToMaintenanceWorkOrderDTOs(maintenanceWorkOrdersList,convertCriteria);
		
		MaintenanceWorkOrderPageDTO maintenanceWorkOrderPageDTO = new MaintenanceWorkOrderPageDTO();
		maintenanceWorkOrderPageDTO.setMaintenanceWorkOrders(maintenanceWorkOrderDTOs);
		maintenanceWorkOrderPageDTO.setTotalElements(maintenanceWorkOrders.getTotalElements());
		return ResponseEntity.ok(maintenanceWorkOrderPageDTO);
	}

	public List<MaintenanceWorkOrderDTO> convertMaintenanceWorkOrdersToMaintenanceWorkOrderDTOs(List<MaintenanceWorkOrder> maintenanceWorkOrders, MaintenanceWorkOrderConvertCriteriaDTO convertCriteria) {
		
		List<MaintenanceWorkOrderDTO> maintenanceWorkOrderDTOs = new ArrayList<MaintenanceWorkOrderDTO>();
		
		for (MaintenanceWorkOrder maintenanceWorkOrder : maintenanceWorkOrders) {
			maintenanceWorkOrderDTOs.add(convertMaintenanceWorkOrderToMaintenanceWorkOrderDTO(maintenanceWorkOrder,convertCriteria));
		}
		
		return maintenanceWorkOrderDTOs;

	}
	
	public MaintenanceWorkOrderDTO convertMaintenanceWorkOrderToMaintenanceWorkOrderDTO(MaintenanceWorkOrder maintenanceWorkOrder, MaintenanceWorkOrderConvertCriteriaDTO convertCriteria) {
		
		MaintenanceWorkOrderDTO maintenanceWorkOrderDTO = new MaintenanceWorkOrderDTO();

		maintenanceWorkOrderDTO.setMaintenanceWorkOrderId(maintenanceWorkOrder.getMaintenanceWorkOrderId());

		maintenanceWorkOrderDTO.setScheduledDate(maintenanceWorkOrder.getScheduledDate());

		maintenanceWorkOrderDTO.setCompletionDate(maintenanceWorkOrder.getCompletionDate());

		maintenanceWorkOrderDTO.setTechnicianName(maintenanceWorkOrder.getTechnicianName());

		maintenanceWorkOrderDTO.setPriority(maintenanceWorkOrder.getPriority());

		maintenanceWorkOrderDTO.setStatus(maintenanceWorkOrder.getStatus());
		
		return maintenanceWorkOrderDTO;
	}

	public ResultDTO updateMaintenanceWorkOrder(MaintenanceWorkOrderDTO maintenanceWorkOrderDTO, RequestDTO requestDTO) {
		
		MaintenanceWorkOrder maintenanceWorkOrder = maintenanceWorkOrderDao.getById(maintenanceWorkOrderDTO.getMaintenanceWorkOrderId());
		
		maintenanceWorkOrder.setMaintenanceWorkOrderId(ControllerUtils.setValue(maintenanceWorkOrder.getMaintenanceWorkOrderId(), maintenanceWorkOrderDTO.getMaintenanceWorkOrderId()));
		
		maintenanceWorkOrder.setScheduledDate(ControllerUtils.setValue(maintenanceWorkOrder.getScheduledDate(), maintenanceWorkOrderDTO.getScheduledDate()));
		
		maintenanceWorkOrder.setCompletionDate(ControllerUtils.setValue(maintenanceWorkOrder.getCompletionDate(), maintenanceWorkOrderDTO.getCompletionDate()));
		
		maintenanceWorkOrder.setTechnicianName(ControllerUtils.setValue(maintenanceWorkOrder.getTechnicianName(), maintenanceWorkOrderDTO.getTechnicianName()));
		
		maintenanceWorkOrder.setPriority(ControllerUtils.setValue(maintenanceWorkOrder.getPriority(), maintenanceWorkOrderDTO.getPriority()));
		
		maintenanceWorkOrder.setStatus(ControllerUtils.setValue(maintenanceWorkOrder.getStatus(), maintenanceWorkOrderDTO.getStatus()));

        maintenanceWorkOrder = maintenanceWorkOrderDao.save(maintenanceWorkOrder);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public MaintenanceWorkOrderDTO getMaintenanceWorkOrderDTOById(Integer maintenanceWorkOrderId) {
	
		MaintenanceWorkOrder maintenanceWorkOrder = maintenanceWorkOrderDao.getById(maintenanceWorkOrderId);
		
		MaintenanceWorkOrderConvertCriteriaDTO convertCriteria = new MaintenanceWorkOrderConvertCriteriaDTO();
		return(this.convertMaintenanceWorkOrderToMaintenanceWorkOrderDTO(maintenanceWorkOrder,convertCriteria));
	}

}
