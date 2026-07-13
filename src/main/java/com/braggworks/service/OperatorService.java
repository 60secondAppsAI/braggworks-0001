package com.braggworks.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggworks.domain.Operator;
import com.braggworks.dto.OperatorDTO;
import com.braggworks.dto.OperatorSearchDTO;
import com.braggworks.dto.OperatorPageDTO;
import com.braggworks.dto.OperatorConvertCriteriaDTO;
import com.braggworks.service.GenericService;
import com.braggworks.dto.common.RequestDTO;
import com.braggworks.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface OperatorService extends GenericService<Operator, Integer> {

	List<Operator> findAll();

	ResultDTO addOperator(OperatorDTO operatorDTO, RequestDTO requestDTO);

	ResultDTO updateOperator(OperatorDTO operatorDTO, RequestDTO requestDTO);

    Page<Operator> getAllOperators(Pageable pageable);

    Page<Operator> getAllOperators(Specification<Operator> spec, Pageable pageable);

	ResponseEntity<OperatorPageDTO> getOperators(OperatorSearchDTO operatorSearchDTO);
	
	List<OperatorDTO> convertOperatorsToOperatorDTOs(List<Operator> operators, OperatorConvertCriteriaDTO convertCriteria);

	OperatorDTO getOperatorDTOById(Integer operatorId);



	
}
