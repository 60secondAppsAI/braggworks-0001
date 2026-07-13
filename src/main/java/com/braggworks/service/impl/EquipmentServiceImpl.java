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
import com.braggworks.dao.EquipmentDAO;
import com.braggworks.domain.Equipment;
import com.braggworks.dto.EquipmentDTO;
import com.braggworks.dto.EquipmentSearchDTO;
import com.braggworks.dto.EquipmentPageDTO;
import com.braggworks.dto.EquipmentConvertCriteriaDTO;
import com.braggworks.dto.common.RequestDTO;
import com.braggworks.dto.common.ResultDTO;
import com.braggworks.service.EquipmentService;
import com.braggworks.util.ControllerUtils;


@Service
public class EquipmentServiceImpl extends GenericServiceImpl<Equipment, Integer> implements EquipmentService {

    private final static Logger logger = LoggerFactory.getLogger(EquipmentServiceImpl.class);

	@Autowired
	EquipmentDAO equipmentDao;

	

	@Override
	public GenericDAO<Equipment, Integer> getDAO() {
		return (GenericDAO<Equipment, Integer>) equipmentDao;
	}
	
	public List<Equipment> findAll () {
		List<Equipment> equipments = equipmentDao.findAll();
		
		return equipments;	
		
	}

	public ResultDTO addEquipment(EquipmentDTO equipmentDTO, RequestDTO requestDTO) {

		Equipment equipment = new Equipment();

		equipment.setEquipmentId(equipmentDTO.getEquipmentId());

		equipment.setAssetId(equipmentDTO.getAssetId());

		equipment.setEquipmentName(equipmentDTO.getEquipmentName());

		equipment.setEquipmentType(equipmentDTO.getEquipmentType());

		equipment.setManufacturer(equipmentDTO.getManufacturer());

		equipment.setModel(equipmentDTO.getModel());

		equipment.setSerialNumber(equipmentDTO.getSerialNumber());

		equipment.setRoom(equipmentDTO.getRoom());

		equipment.setRack(equipmentDTO.getRack());

		equipment.setRackUnitPosition(equipmentDTO.getRackUnitPosition());

		equipment.setIpAddress(equipmentDTO.getIpAddress());

		equipment.setOperationalStatus(equipmentDTO.getOperationalStatus());

		equipment.setHealthScore(equipmentDTO.getHealthScore());

		equipment.setPowerDraw(equipmentDTO.getPowerDraw());

		equipment.setTemperature(equipmentDTO.getTemperature());

		equipment.setCpuUtilization(equipmentDTO.getCpuUtilization());

		equipment.setMemoryUtilization(equipmentDTO.getMemoryUtilization());

		equipment.setStorageUtilization(equipmentDTO.getStorageUtilization());

		equipment.setNetworkUtilization(equipmentDTO.getNetworkUtilization());

		equipment.setFirmwareVersion(equipmentDTO.getFirmwareVersion());

		equipment.setInstalledDate(equipmentDTO.getInstalledDate());

		equipment.setWarrantyExpiration(equipmentDTO.getWarrantyExpiration());

		equipment.setLastMaintenanceDate(equipmentDTO.getLastMaintenanceDate());

		equipment.setNextMaintenanceDate(equipmentDTO.getNextMaintenanceDate());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		equipment = equipmentDao.save(equipment);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Equipment> getAllEquipments(Pageable pageable) {
		return equipmentDao.findAll(pageable);
	}

	public Page<Equipment> getAllEquipments(Specification<Equipment> spec, Pageable pageable) {
		return equipmentDao.findAll(spec, pageable);
	}

	public ResponseEntity<EquipmentPageDTO> getEquipments(EquipmentSearchDTO equipmentSearchDTO) {
	
			Integer equipmentId = equipmentSearchDTO.getEquipmentId(); 
 			String assetId = equipmentSearchDTO.getAssetId(); 
 			String equipmentName = equipmentSearchDTO.getEquipmentName(); 
 			String equipmentType = equipmentSearchDTO.getEquipmentType(); 
 			String manufacturer = equipmentSearchDTO.getManufacturer(); 
 			String model = equipmentSearchDTO.getModel(); 
 			String serialNumber = equipmentSearchDTO.getSerialNumber(); 
    			String ipAddress = equipmentSearchDTO.getIpAddress(); 
 			String operationalStatus = equipmentSearchDTO.getOperationalStatus(); 
        			String firmwareVersion = equipmentSearchDTO.getFirmwareVersion(); 
 			Date installedDate = equipmentSearchDTO.getInstalledDate();
 			Date warrantyExpiration = equipmentSearchDTO.getWarrantyExpiration();
 			Date lastMaintenanceDate = equipmentSearchDTO.getLastMaintenanceDate();
 			Date nextMaintenanceDate = equipmentSearchDTO.getNextMaintenanceDate();
 			String sortBy = equipmentSearchDTO.getSortBy();
			String sortOrder = equipmentSearchDTO.getSortOrder();
			String searchQuery = equipmentSearchDTO.getSearchQuery();
			Integer page = equipmentSearchDTO.getPage();
			Integer size = equipmentSearchDTO.getSize();

	        Specification<Equipment> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, equipmentId, "equipmentId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, assetId, "assetId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, equipmentName, "equipmentName"); 
			
			spec = ControllerUtils.andIfNecessary(spec, equipmentType, "equipmentType"); 
			
			spec = ControllerUtils.andIfNecessary(spec, manufacturer, "manufacturer"); 
			
			spec = ControllerUtils.andIfNecessary(spec, model, "model"); 
			
			spec = ControllerUtils.andIfNecessary(spec, serialNumber, "serialNumber"); 
			
			
			
			
			spec = ControllerUtils.andIfNecessary(spec, ipAddress, "ipAddress"); 
			
			spec = ControllerUtils.andIfNecessary(spec, operationalStatus, "operationalStatus"); 
			
			
			
			
			
			
			
			
			spec = ControllerUtils.andIfNecessary(spec, firmwareVersion, "firmwareVersion"); 
			
			spec = ControllerUtils.andIfNecessary(spec, installedDate, "installedDate");
			
			spec = ControllerUtils.andIfNecessary(spec, warrantyExpiration, "warrantyExpiration");
			
			spec = ControllerUtils.andIfNecessary(spec, lastMaintenanceDate, "lastMaintenanceDate");
			
			spec = ControllerUtils.andIfNecessary(spec, nextMaintenanceDate, "nextMaintenanceDate");
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("assetId")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("equipmentName")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("equipmentType")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("manufacturer")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("model")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("serialNumber")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("ipAddress")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("operationalStatus")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("firmwareVersion")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Equipment> equipments = this.getAllEquipments(spec, pageable);
		
		//System.out.println(String.valueOf(equipments.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(equipments.getTotalPages()));
		
		List<Equipment> equipmentsList = equipments.getContent();
		
		EquipmentConvertCriteriaDTO convertCriteria = new EquipmentConvertCriteriaDTO();
		List<EquipmentDTO> equipmentDTOs = this.convertEquipmentsToEquipmentDTOs(equipmentsList,convertCriteria);
		
		EquipmentPageDTO equipmentPageDTO = new EquipmentPageDTO();
		equipmentPageDTO.setEquipments(equipmentDTOs);
		equipmentPageDTO.setTotalElements(equipments.getTotalElements());
		return ResponseEntity.ok(equipmentPageDTO);
	}

	public List<EquipmentDTO> convertEquipmentsToEquipmentDTOs(List<Equipment> equipments, EquipmentConvertCriteriaDTO convertCriteria) {
		
		List<EquipmentDTO> equipmentDTOs = new ArrayList<EquipmentDTO>();
		
		for (Equipment equipment : equipments) {
			equipmentDTOs.add(convertEquipmentToEquipmentDTO(equipment,convertCriteria));
		}
		
		return equipmentDTOs;

	}
	
	public EquipmentDTO convertEquipmentToEquipmentDTO(Equipment equipment, EquipmentConvertCriteriaDTO convertCriteria) {
		
		EquipmentDTO equipmentDTO = new EquipmentDTO();

		equipmentDTO.setEquipmentId(equipment.getEquipmentId());

		equipmentDTO.setAssetId(equipment.getAssetId());

		equipmentDTO.setEquipmentName(equipment.getEquipmentName());

		equipmentDTO.setEquipmentType(equipment.getEquipmentType());

		equipmentDTO.setManufacturer(equipment.getManufacturer());

		equipmentDTO.setModel(equipment.getModel());

		equipmentDTO.setSerialNumber(equipment.getSerialNumber());

		equipmentDTO.setRoom(equipment.getRoom());

		equipmentDTO.setRack(equipment.getRack());

		equipmentDTO.setRackUnitPosition(equipment.getRackUnitPosition());

		equipmentDTO.setIpAddress(equipment.getIpAddress());

		equipmentDTO.setOperationalStatus(equipment.getOperationalStatus());

		equipmentDTO.setHealthScore(equipment.getHealthScore());

		equipmentDTO.setPowerDraw(equipment.getPowerDraw());

		equipmentDTO.setTemperature(equipment.getTemperature());

		equipmentDTO.setCpuUtilization(equipment.getCpuUtilization());

		equipmentDTO.setMemoryUtilization(equipment.getMemoryUtilization());

		equipmentDTO.setStorageUtilization(equipment.getStorageUtilization());

		equipmentDTO.setNetworkUtilization(equipment.getNetworkUtilization());

		equipmentDTO.setFirmwareVersion(equipment.getFirmwareVersion());

		equipmentDTO.setInstalledDate(equipment.getInstalledDate());

		equipmentDTO.setWarrantyExpiration(equipment.getWarrantyExpiration());

		equipmentDTO.setLastMaintenanceDate(equipment.getLastMaintenanceDate());

		equipmentDTO.setNextMaintenanceDate(equipment.getNextMaintenanceDate());
		
		return equipmentDTO;
	}

	public ResultDTO updateEquipment(EquipmentDTO equipmentDTO, RequestDTO requestDTO) {
		
		Equipment equipment = equipmentDao.getById(equipmentDTO.getEquipmentId());
		
		equipment.setEquipmentId(ControllerUtils.setValue(equipment.getEquipmentId(), equipmentDTO.getEquipmentId()));
		
		equipment.setAssetId(ControllerUtils.setValue(equipment.getAssetId(), equipmentDTO.getAssetId()));
		
		equipment.setEquipmentName(ControllerUtils.setValue(equipment.getEquipmentName(), equipmentDTO.getEquipmentName()));
		
		equipment.setEquipmentType(ControllerUtils.setValue(equipment.getEquipmentType(), equipmentDTO.getEquipmentType()));
		
		equipment.setManufacturer(ControllerUtils.setValue(equipment.getManufacturer(), equipmentDTO.getManufacturer()));
		
		equipment.setModel(ControllerUtils.setValue(equipment.getModel(), equipmentDTO.getModel()));
		
		equipment.setSerialNumber(ControllerUtils.setValue(equipment.getSerialNumber(), equipmentDTO.getSerialNumber()));
		
		equipment.setRoom(ControllerUtils.setValue(equipment.getRoom(), equipmentDTO.getRoom()));
		
		equipment.setRack(ControllerUtils.setValue(equipment.getRack(), equipmentDTO.getRack()));
		
		equipment.setRackUnitPosition(ControllerUtils.setValue(equipment.getRackUnitPosition(), equipmentDTO.getRackUnitPosition()));
		
		equipment.setIpAddress(ControllerUtils.setValue(equipment.getIpAddress(), equipmentDTO.getIpAddress()));
		
		equipment.setOperationalStatus(ControllerUtils.setValue(equipment.getOperationalStatus(), equipmentDTO.getOperationalStatus()));
		
		equipment.setHealthScore(ControllerUtils.setValue(equipment.getHealthScore(), equipmentDTO.getHealthScore()));
		
		equipment.setPowerDraw(ControllerUtils.setValue(equipment.getPowerDraw(), equipmentDTO.getPowerDraw()));
		
		equipment.setTemperature(ControllerUtils.setValue(equipment.getTemperature(), equipmentDTO.getTemperature()));
		
		equipment.setCpuUtilization(ControllerUtils.setValue(equipment.getCpuUtilization(), equipmentDTO.getCpuUtilization()));
		
		equipment.setMemoryUtilization(ControllerUtils.setValue(equipment.getMemoryUtilization(), equipmentDTO.getMemoryUtilization()));
		
		equipment.setStorageUtilization(ControllerUtils.setValue(equipment.getStorageUtilization(), equipmentDTO.getStorageUtilization()));
		
		equipment.setNetworkUtilization(ControllerUtils.setValue(equipment.getNetworkUtilization(), equipmentDTO.getNetworkUtilization()));
		
		equipment.setFirmwareVersion(ControllerUtils.setValue(equipment.getFirmwareVersion(), equipmentDTO.getFirmwareVersion()));
		
		equipment.setInstalledDate(ControllerUtils.setValue(equipment.getInstalledDate(), equipmentDTO.getInstalledDate()));
		
		equipment.setWarrantyExpiration(ControllerUtils.setValue(equipment.getWarrantyExpiration(), equipmentDTO.getWarrantyExpiration()));
		
		equipment.setLastMaintenanceDate(ControllerUtils.setValue(equipment.getLastMaintenanceDate(), equipmentDTO.getLastMaintenanceDate()));
		
		equipment.setNextMaintenanceDate(ControllerUtils.setValue(equipment.getNextMaintenanceDate(), equipmentDTO.getNextMaintenanceDate()));

        equipment = equipmentDao.save(equipment);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public EquipmentDTO getEquipmentDTOById(Integer equipmentId) {
	
		Equipment equipment = equipmentDao.getById(equipmentId);
		
		EquipmentConvertCriteriaDTO convertCriteria = new EquipmentConvertCriteriaDTO();
		return(this.convertEquipmentToEquipmentDTO(equipment,convertCriteria));
	}

}
