package com.braggworks.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggworks.domain.MaintenanceWorkOrder;
import com.braggworks.dto.MaintenanceWorkOrderDTO;
import com.braggworks.dto.MaintenanceWorkOrderSearchDTO;
import com.braggworks.dto.MaintenanceWorkOrderPageDTO;
import com.braggworks.dto.MaintenanceWorkOrderConvertCriteriaDTO;
import com.braggworks.service.GenericService;
import com.braggworks.dto.common.RequestDTO;
import com.braggworks.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface MaintenanceWorkOrderService extends GenericService<MaintenanceWorkOrder, Integer> {

	List<MaintenanceWorkOrder> findAll();

	ResultDTO addMaintenanceWorkOrder(MaintenanceWorkOrderDTO maintenanceWorkOrderDTO, RequestDTO requestDTO);

	ResultDTO updateMaintenanceWorkOrder(MaintenanceWorkOrderDTO maintenanceWorkOrderDTO, RequestDTO requestDTO);

    Page<MaintenanceWorkOrder> getAllMaintenanceWorkOrders(Pageable pageable);

    Page<MaintenanceWorkOrder> getAllMaintenanceWorkOrders(Specification<MaintenanceWorkOrder> spec, Pageable pageable);

	ResponseEntity<MaintenanceWorkOrderPageDTO> getMaintenanceWorkOrders(MaintenanceWorkOrderSearchDTO maintenanceWorkOrderSearchDTO);
	
	List<MaintenanceWorkOrderDTO> convertMaintenanceWorkOrdersToMaintenanceWorkOrderDTOs(List<MaintenanceWorkOrder> maintenanceWorkOrders, MaintenanceWorkOrderConvertCriteriaDTO convertCriteria);

	MaintenanceWorkOrderDTO getMaintenanceWorkOrderDTOById(Integer maintenanceWorkOrderId);



	
}
