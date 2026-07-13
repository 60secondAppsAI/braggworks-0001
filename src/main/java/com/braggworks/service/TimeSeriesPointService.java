package com.braggworks.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggworks.domain.TimeSeriesPoint;
import com.braggworks.dto.TimeSeriesPointDTO;
import com.braggworks.dto.TimeSeriesPointSearchDTO;
import com.braggworks.dto.TimeSeriesPointPageDTO;
import com.braggworks.dto.TimeSeriesPointConvertCriteriaDTO;
import com.braggworks.service.GenericService;
import com.braggworks.dto.common.RequestDTO;
import com.braggworks.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface TimeSeriesPointService extends GenericService<TimeSeriesPoint, Integer> {

	List<TimeSeriesPoint> findAll();

	ResultDTO addTimeSeriesPoint(TimeSeriesPointDTO timeSeriesPointDTO, RequestDTO requestDTO);

	ResultDTO updateTimeSeriesPoint(TimeSeriesPointDTO timeSeriesPointDTO, RequestDTO requestDTO);

    Page<TimeSeriesPoint> getAllTimeSeriesPoints(Pageable pageable);

    Page<TimeSeriesPoint> getAllTimeSeriesPoints(Specification<TimeSeriesPoint> spec, Pageable pageable);

	ResponseEntity<TimeSeriesPointPageDTO> getTimeSeriesPoints(TimeSeriesPointSearchDTO timeSeriesPointSearchDTO);
	
	List<TimeSeriesPointDTO> convertTimeSeriesPointsToTimeSeriesPointDTOs(List<TimeSeriesPoint> timeSeriesPoints, TimeSeriesPointConvertCriteriaDTO convertCriteria);

	TimeSeriesPointDTO getTimeSeriesPointDTOById(Integer timeSeriesPointId);



	
}
