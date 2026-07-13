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
import com.braggworks.dao.FloorplanDAO;
import com.braggworks.domain.Floorplan;
import com.braggworks.dto.FloorplanDTO;
import com.braggworks.dto.FloorplanSearchDTO;
import com.braggworks.dto.FloorplanPageDTO;
import com.braggworks.dto.FloorplanConvertCriteriaDTO;
import com.braggworks.dto.common.RequestDTO;
import com.braggworks.dto.common.ResultDTO;
import com.braggworks.service.FloorplanService;
import com.braggworks.util.ControllerUtils;


@Service
public class FloorplanServiceImpl extends GenericServiceImpl<Floorplan, Integer> implements FloorplanService {

    private final static Logger logger = LoggerFactory.getLogger(FloorplanServiceImpl.class);

	@Autowired
	FloorplanDAO floorplanDao;

	

	@Override
	public GenericDAO<Floorplan, Integer> getDAO() {
		return (GenericDAO<Floorplan, Integer>) floorplanDao;
	}
	
	public List<Floorplan> findAll () {
		List<Floorplan> floorplans = floorplanDao.findAll();
		
		return floorplans;	
		
	}

	public ResultDTO addFloorplan(FloorplanDTO floorplanDTO, RequestDTO requestDTO) {

		Floorplan floorplan = new Floorplan();

		floorplan.setFloorplanId(floorplanDTO.getFloorplanId());

		floorplan.setFacilitySelector(floorplanDTO.getFacilitySelector());

		floorplan.setFloorRoomSelector(floorplanDTO.getFloorRoomSelector());

		floorplan.setEquipmentRows(floorplanDTO.getEquipmentRows());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		floorplan = floorplanDao.save(floorplan);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Floorplan> getAllFloorplans(Pageable pageable) {
		return floorplanDao.findAll(pageable);
	}

	public Page<Floorplan> getAllFloorplans(Specification<Floorplan> spec, Pageable pageable) {
		return floorplanDao.findAll(spec, pageable);
	}

	public ResponseEntity<FloorplanPageDTO> getFloorplans(FloorplanSearchDTO floorplanSearchDTO) {
	
			Integer floorplanId = floorplanSearchDTO.getFloorplanId(); 
 			String facilitySelector = floorplanSearchDTO.getFacilitySelector(); 
 			String floorRoomSelector = floorplanSearchDTO.getFloorRoomSelector(); 
  			String sortBy = floorplanSearchDTO.getSortBy();
			String sortOrder = floorplanSearchDTO.getSortOrder();
			String searchQuery = floorplanSearchDTO.getSearchQuery();
			Integer page = floorplanSearchDTO.getPage();
			Integer size = floorplanSearchDTO.getSize();

	        Specification<Floorplan> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, floorplanId, "floorplanId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, facilitySelector, "facilitySelector"); 
			
			spec = ControllerUtils.andIfNecessary(spec, floorRoomSelector, "floorRoomSelector"); 
			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("facilitySelector")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("floorRoomSelector")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Floorplan> floorplans = this.getAllFloorplans(spec, pageable);
		
		//System.out.println(String.valueOf(floorplans.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(floorplans.getTotalPages()));
		
		List<Floorplan> floorplansList = floorplans.getContent();
		
		FloorplanConvertCriteriaDTO convertCriteria = new FloorplanConvertCriteriaDTO();
		List<FloorplanDTO> floorplanDTOs = this.convertFloorplansToFloorplanDTOs(floorplansList,convertCriteria);
		
		FloorplanPageDTO floorplanPageDTO = new FloorplanPageDTO();
		floorplanPageDTO.setFloorplans(floorplanDTOs);
		floorplanPageDTO.setTotalElements(floorplans.getTotalElements());
		return ResponseEntity.ok(floorplanPageDTO);
	}

	public List<FloorplanDTO> convertFloorplansToFloorplanDTOs(List<Floorplan> floorplans, FloorplanConvertCriteriaDTO convertCriteria) {
		
		List<FloorplanDTO> floorplanDTOs = new ArrayList<FloorplanDTO>();
		
		for (Floorplan floorplan : floorplans) {
			floorplanDTOs.add(convertFloorplanToFloorplanDTO(floorplan,convertCriteria));
		}
		
		return floorplanDTOs;

	}
	
	public FloorplanDTO convertFloorplanToFloorplanDTO(Floorplan floorplan, FloorplanConvertCriteriaDTO convertCriteria) {
		
		FloorplanDTO floorplanDTO = new FloorplanDTO();

		floorplanDTO.setFloorplanId(floorplan.getFloorplanId());

		floorplanDTO.setFacilitySelector(floorplan.getFacilitySelector());

		floorplanDTO.setFloorRoomSelector(floorplan.getFloorRoomSelector());

		floorplanDTO.setEquipmentRows(floorplan.getEquipmentRows());
		
		return floorplanDTO;
	}

	public ResultDTO updateFloorplan(FloorplanDTO floorplanDTO, RequestDTO requestDTO) {
		
		Floorplan floorplan = floorplanDao.getById(floorplanDTO.getFloorplanId());
		
		floorplan.setFloorplanId(ControllerUtils.setValue(floorplan.getFloorplanId(), floorplanDTO.getFloorplanId()));
		
		floorplan.setFacilitySelector(ControllerUtils.setValue(floorplan.getFacilitySelector(), floorplanDTO.getFacilitySelector()));
		
		floorplan.setFloorRoomSelector(ControllerUtils.setValue(floorplan.getFloorRoomSelector(), floorplanDTO.getFloorRoomSelector()));
		
		floorplan.setEquipmentRows(ControllerUtils.setValue(floorplan.getEquipmentRows(), floorplanDTO.getEquipmentRows()));

        floorplan = floorplanDao.save(floorplan);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public FloorplanDTO getFloorplanDTOById(Integer floorplanId) {
	
		Floorplan floorplan = floorplanDao.getById(floorplanId);
		
		FloorplanConvertCriteriaDTO convertCriteria = new FloorplanConvertCriteriaDTO();
		return(this.convertFloorplanToFloorplanDTO(floorplan,convertCriteria));
	}

}
