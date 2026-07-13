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
import com.braggworks.dao.ActivityEventDAO;
import com.braggworks.domain.ActivityEvent;
import com.braggworks.dto.ActivityEventDTO;
import com.braggworks.dto.ActivityEventSearchDTO;
import com.braggworks.dto.ActivityEventPageDTO;
import com.braggworks.dto.ActivityEventConvertCriteriaDTO;
import com.braggworks.dto.common.RequestDTO;
import com.braggworks.dto.common.ResultDTO;
import com.braggworks.service.ActivityEventService;
import com.braggworks.util.ControllerUtils;


@Service
public class ActivityEventServiceImpl extends GenericServiceImpl<ActivityEvent, Integer> implements ActivityEventService {

    private final static Logger logger = LoggerFactory.getLogger(ActivityEventServiceImpl.class);

	@Autowired
	ActivityEventDAO activityEventDao;

	

	@Override
	public GenericDAO<ActivityEvent, Integer> getDAO() {
		return (GenericDAO<ActivityEvent, Integer>) activityEventDao;
	}
	
	public List<ActivityEvent> findAll () {
		List<ActivityEvent> activityEvents = activityEventDao.findAll();
		
		return activityEvents;	
		
	}

	public ResultDTO addActivityEvent(ActivityEventDTO activityEventDTO, RequestDTO requestDTO) {

		ActivityEvent activityEvent = new ActivityEvent();

		activityEvent.setActivityEventId(activityEventDTO.getActivityEventId());

		activityEvent.setDescription(activityEventDTO.getDescription());

		activityEvent.setActivityTime(activityEventDTO.getActivityTime());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		activityEvent = activityEventDao.save(activityEvent);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<ActivityEvent> getAllActivityEvents(Pageable pageable) {
		return activityEventDao.findAll(pageable);
	}

	public Page<ActivityEvent> getAllActivityEvents(Specification<ActivityEvent> spec, Pageable pageable) {
		return activityEventDao.findAll(spec, pageable);
	}

	public ResponseEntity<ActivityEventPageDTO> getActivityEvents(ActivityEventSearchDTO activityEventSearchDTO) {
	
			Integer activityEventId = activityEventSearchDTO.getActivityEventId(); 
 			String description = activityEventSearchDTO.getDescription(); 
 			Date activityTime = activityEventSearchDTO.getActivityTime();
 			String sortBy = activityEventSearchDTO.getSortBy();
			String sortOrder = activityEventSearchDTO.getSortOrder();
			String searchQuery = activityEventSearchDTO.getSearchQuery();
			Integer page = activityEventSearchDTO.getPage();
			Integer size = activityEventSearchDTO.getSize();

	        Specification<ActivityEvent> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, activityEventId, "activityEventId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			
			spec = ControllerUtils.andIfNecessary(spec, activityTime, "activityTime");
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<ActivityEvent> activityEvents = this.getAllActivityEvents(spec, pageable);
		
		//System.out.println(String.valueOf(activityEvents.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(activityEvents.getTotalPages()));
		
		List<ActivityEvent> activityEventsList = activityEvents.getContent();
		
		ActivityEventConvertCriteriaDTO convertCriteria = new ActivityEventConvertCriteriaDTO();
		List<ActivityEventDTO> activityEventDTOs = this.convertActivityEventsToActivityEventDTOs(activityEventsList,convertCriteria);
		
		ActivityEventPageDTO activityEventPageDTO = new ActivityEventPageDTO();
		activityEventPageDTO.setActivityEvents(activityEventDTOs);
		activityEventPageDTO.setTotalElements(activityEvents.getTotalElements());
		return ResponseEntity.ok(activityEventPageDTO);
	}

	public List<ActivityEventDTO> convertActivityEventsToActivityEventDTOs(List<ActivityEvent> activityEvents, ActivityEventConvertCriteriaDTO convertCriteria) {
		
		List<ActivityEventDTO> activityEventDTOs = new ArrayList<ActivityEventDTO>();
		
		for (ActivityEvent activityEvent : activityEvents) {
			activityEventDTOs.add(convertActivityEventToActivityEventDTO(activityEvent,convertCriteria));
		}
		
		return activityEventDTOs;

	}
	
	public ActivityEventDTO convertActivityEventToActivityEventDTO(ActivityEvent activityEvent, ActivityEventConvertCriteriaDTO convertCriteria) {
		
		ActivityEventDTO activityEventDTO = new ActivityEventDTO();

		activityEventDTO.setActivityEventId(activityEvent.getActivityEventId());

		activityEventDTO.setDescription(activityEvent.getDescription());

		activityEventDTO.setActivityTime(activityEvent.getActivityTime());
		
		return activityEventDTO;
	}

	public ResultDTO updateActivityEvent(ActivityEventDTO activityEventDTO, RequestDTO requestDTO) {
		
		ActivityEvent activityEvent = activityEventDao.getById(activityEventDTO.getActivityEventId());
		
		activityEvent.setActivityEventId(ControllerUtils.setValue(activityEvent.getActivityEventId(), activityEventDTO.getActivityEventId()));
		
		activityEvent.setDescription(ControllerUtils.setValue(activityEvent.getDescription(), activityEventDTO.getDescription()));
		
		activityEvent.setActivityTime(ControllerUtils.setValue(activityEvent.getActivityTime(), activityEventDTO.getActivityTime()));

        activityEvent = activityEventDao.save(activityEvent);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ActivityEventDTO getActivityEventDTOById(Integer activityEventId) {
	
		ActivityEvent activityEvent = activityEventDao.getById(activityEventId);
		
		ActivityEventConvertCriteriaDTO convertCriteria = new ActivityEventConvertCriteriaDTO();
		return(this.convertActivityEventToActivityEventDTO(activityEvent,convertCriteria));
	}

}
