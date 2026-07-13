package com.braggworks.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggworks.domain.ActivityEvent;
import com.braggworks.dto.ActivityEventDTO;
import com.braggworks.dto.ActivityEventSearchDTO;
import com.braggworks.dto.ActivityEventPageDTO;
import com.braggworks.dto.ActivityEventConvertCriteriaDTO;
import com.braggworks.service.GenericService;
import com.braggworks.dto.common.RequestDTO;
import com.braggworks.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ActivityEventService extends GenericService<ActivityEvent, Integer> {

	List<ActivityEvent> findAll();

	ResultDTO addActivityEvent(ActivityEventDTO activityEventDTO, RequestDTO requestDTO);

	ResultDTO updateActivityEvent(ActivityEventDTO activityEventDTO, RequestDTO requestDTO);

    Page<ActivityEvent> getAllActivityEvents(Pageable pageable);

    Page<ActivityEvent> getAllActivityEvents(Specification<ActivityEvent> spec, Pageable pageable);

	ResponseEntity<ActivityEventPageDTO> getActivityEvents(ActivityEventSearchDTO activityEventSearchDTO);
	
	List<ActivityEventDTO> convertActivityEventsToActivityEventDTOs(List<ActivityEvent> activityEvents, ActivityEventConvertCriteriaDTO convertCriteria);

	ActivityEventDTO getActivityEventDTOById(Integer activityEventId);



	
}
