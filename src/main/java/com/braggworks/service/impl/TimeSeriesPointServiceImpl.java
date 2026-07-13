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
import com.braggworks.dao.TimeSeriesPointDAO;
import com.braggworks.domain.TimeSeriesPoint;
import com.braggworks.dto.TimeSeriesPointDTO;
import com.braggworks.dto.TimeSeriesPointSearchDTO;
import com.braggworks.dto.TimeSeriesPointPageDTO;
import com.braggworks.dto.TimeSeriesPointConvertCriteriaDTO;
import com.braggworks.dto.common.RequestDTO;
import com.braggworks.dto.common.ResultDTO;
import com.braggworks.service.TimeSeriesPointService;
import com.braggworks.util.ControllerUtils;


@Service
public class TimeSeriesPointServiceImpl extends GenericServiceImpl<TimeSeriesPoint, Integer> implements TimeSeriesPointService {

    private final static Logger logger = LoggerFactory.getLogger(TimeSeriesPointServiceImpl.class);

	@Autowired
	TimeSeriesPointDAO timeSeriesPointDao;

	

	@Override
	public GenericDAO<TimeSeriesPoint, Integer> getDAO() {
		return (GenericDAO<TimeSeriesPoint, Integer>) timeSeriesPointDao;
	}
	
	public List<TimeSeriesPoint> findAll () {
		List<TimeSeriesPoint> timeSeriesPoints = timeSeriesPointDao.findAll();
		
		return timeSeriesPoints;	
		
	}

	public ResultDTO addTimeSeriesPoint(TimeSeriesPointDTO timeSeriesPointDTO, RequestDTO requestDTO) {

		TimeSeriesPoint timeSeriesPoint = new TimeSeriesPoint();

		timeSeriesPoint.setTimeSeriesPointId(timeSeriesPointDTO.getTimeSeriesPointId());

		timeSeriesPoint.setTime(timeSeriesPointDTO.getTime());

		timeSeriesPoint.setMetricValue(timeSeriesPointDTO.getMetricValue());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		timeSeriesPoint = timeSeriesPointDao.save(timeSeriesPoint);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<TimeSeriesPoint> getAllTimeSeriesPoints(Pageable pageable) {
		return timeSeriesPointDao.findAll(pageable);
	}

	public Page<TimeSeriesPoint> getAllTimeSeriesPoints(Specification<TimeSeriesPoint> spec, Pageable pageable) {
		return timeSeriesPointDao.findAll(spec, pageable);
	}

	public ResponseEntity<TimeSeriesPointPageDTO> getTimeSeriesPoints(TimeSeriesPointSearchDTO timeSeriesPointSearchDTO) {
	
			Integer timeSeriesPointId = timeSeriesPointSearchDTO.getTimeSeriesPointId(); 
 			Date time = timeSeriesPointSearchDTO.getTime();
  			String sortBy = timeSeriesPointSearchDTO.getSortBy();
			String sortOrder = timeSeriesPointSearchDTO.getSortOrder();
			String searchQuery = timeSeriesPointSearchDTO.getSearchQuery();
			Integer page = timeSeriesPointSearchDTO.getPage();
			Integer size = timeSeriesPointSearchDTO.getSize();

	        Specification<TimeSeriesPoint> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, timeSeriesPointId, "timeSeriesPointId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, time, "time");
			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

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

		Page<TimeSeriesPoint> timeSeriesPoints = this.getAllTimeSeriesPoints(spec, pageable);
		
		//System.out.println(String.valueOf(timeSeriesPoints.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(timeSeriesPoints.getTotalPages()));
		
		List<TimeSeriesPoint> timeSeriesPointsList = timeSeriesPoints.getContent();
		
		TimeSeriesPointConvertCriteriaDTO convertCriteria = new TimeSeriesPointConvertCriteriaDTO();
		List<TimeSeriesPointDTO> timeSeriesPointDTOs = this.convertTimeSeriesPointsToTimeSeriesPointDTOs(timeSeriesPointsList,convertCriteria);
		
		TimeSeriesPointPageDTO timeSeriesPointPageDTO = new TimeSeriesPointPageDTO();
		timeSeriesPointPageDTO.setTimeSeriesPoints(timeSeriesPointDTOs);
		timeSeriesPointPageDTO.setTotalElements(timeSeriesPoints.getTotalElements());
		return ResponseEntity.ok(timeSeriesPointPageDTO);
	}

	public List<TimeSeriesPointDTO> convertTimeSeriesPointsToTimeSeriesPointDTOs(List<TimeSeriesPoint> timeSeriesPoints, TimeSeriesPointConvertCriteriaDTO convertCriteria) {
		
		List<TimeSeriesPointDTO> timeSeriesPointDTOs = new ArrayList<TimeSeriesPointDTO>();
		
		for (TimeSeriesPoint timeSeriesPoint : timeSeriesPoints) {
			timeSeriesPointDTOs.add(convertTimeSeriesPointToTimeSeriesPointDTO(timeSeriesPoint,convertCriteria));
		}
		
		return timeSeriesPointDTOs;

	}
	
	public TimeSeriesPointDTO convertTimeSeriesPointToTimeSeriesPointDTO(TimeSeriesPoint timeSeriesPoint, TimeSeriesPointConvertCriteriaDTO convertCriteria) {
		
		TimeSeriesPointDTO timeSeriesPointDTO = new TimeSeriesPointDTO();

		timeSeriesPointDTO.setTimeSeriesPointId(timeSeriesPoint.getTimeSeriesPointId());

		timeSeriesPointDTO.setTime(timeSeriesPoint.getTime());

		timeSeriesPointDTO.setMetricValue(timeSeriesPoint.getMetricValue());
		
		return timeSeriesPointDTO;
	}

	public ResultDTO updateTimeSeriesPoint(TimeSeriesPointDTO timeSeriesPointDTO, RequestDTO requestDTO) {
		
		TimeSeriesPoint timeSeriesPoint = timeSeriesPointDao.getById(timeSeriesPointDTO.getTimeSeriesPointId());
		
		timeSeriesPoint.setTimeSeriesPointId(ControllerUtils.setValue(timeSeriesPoint.getTimeSeriesPointId(), timeSeriesPointDTO.getTimeSeriesPointId()));
		
		timeSeriesPoint.setTime(ControllerUtils.setValue(timeSeriesPoint.getTime(), timeSeriesPointDTO.getTime()));
		
		timeSeriesPoint.setMetricValue(ControllerUtils.setValue(timeSeriesPoint.getMetricValue(), timeSeriesPointDTO.getMetricValue()));

        timeSeriesPoint = timeSeriesPointDao.save(timeSeriesPoint);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public TimeSeriesPointDTO getTimeSeriesPointDTOById(Integer timeSeriesPointId) {
	
		TimeSeriesPoint timeSeriesPoint = timeSeriesPointDao.getById(timeSeriesPointId);
		
		TimeSeriesPointConvertCriteriaDTO convertCriteria = new TimeSeriesPointConvertCriteriaDTO();
		return(this.convertTimeSeriesPointToTimeSeriesPointDTO(timeSeriesPoint,convertCriteria));
	}

}
