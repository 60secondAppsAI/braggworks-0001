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
import com.braggworks.dao.OperatorDAO;
import com.braggworks.domain.Operator;
import com.braggworks.dto.OperatorDTO;
import com.braggworks.dto.OperatorSearchDTO;
import com.braggworks.dto.OperatorPageDTO;
import com.braggworks.dto.OperatorConvertCriteriaDTO;
import com.braggworks.dto.common.RequestDTO;
import com.braggworks.dto.common.ResultDTO;
import com.braggworks.service.OperatorService;
import com.braggworks.util.ControllerUtils;


@Service
public class OperatorServiceImpl extends GenericServiceImpl<Operator, Integer> implements OperatorService {

    private final static Logger logger = LoggerFactory.getLogger(OperatorServiceImpl.class);

	@Autowired
	OperatorDAO operatorDao;

	

	@Override
	public GenericDAO<Operator, Integer> getDAO() {
		return (GenericDAO<Operator, Integer>) operatorDao;
	}
	
	public List<Operator> findAll () {
		List<Operator> operators = operatorDao.findAll();
		
		return operators;	
		
	}

	public ResultDTO addOperator(OperatorDTO operatorDTO, RequestDTO requestDTO) {

		Operator operator = new Operator();

		operator.setOperatorId(operatorDTO.getOperatorId());

		operator.setName(operatorDTO.getName());

		operator.setProfile(operatorDTO.getProfile());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		operator = operatorDao.save(operator);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Operator> getAllOperators(Pageable pageable) {
		return operatorDao.findAll(pageable);
	}

	public Page<Operator> getAllOperators(Specification<Operator> spec, Pageable pageable) {
		return operatorDao.findAll(spec, pageable);
	}

	public ResponseEntity<OperatorPageDTO> getOperators(OperatorSearchDTO operatorSearchDTO) {
	
			Integer operatorId = operatorSearchDTO.getOperatorId(); 
 			String name = operatorSearchDTO.getName(); 
 			String profile = operatorSearchDTO.getProfile(); 
 			String sortBy = operatorSearchDTO.getSortBy();
			String sortOrder = operatorSearchDTO.getSortOrder();
			String searchQuery = operatorSearchDTO.getSearchQuery();
			Integer page = operatorSearchDTO.getPage();
			Integer size = operatorSearchDTO.getSize();

	        Specification<Operator> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, operatorId, "operatorId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, profile, "profile"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("profile")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Operator> operators = this.getAllOperators(spec, pageable);
		
		//System.out.println(String.valueOf(operators.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(operators.getTotalPages()));
		
		List<Operator> operatorsList = operators.getContent();
		
		OperatorConvertCriteriaDTO convertCriteria = new OperatorConvertCriteriaDTO();
		List<OperatorDTO> operatorDTOs = this.convertOperatorsToOperatorDTOs(operatorsList,convertCriteria);
		
		OperatorPageDTO operatorPageDTO = new OperatorPageDTO();
		operatorPageDTO.setOperators(operatorDTOs);
		operatorPageDTO.setTotalElements(operators.getTotalElements());
		return ResponseEntity.ok(operatorPageDTO);
	}

	public List<OperatorDTO> convertOperatorsToOperatorDTOs(List<Operator> operators, OperatorConvertCriteriaDTO convertCriteria) {
		
		List<OperatorDTO> operatorDTOs = new ArrayList<OperatorDTO>();
		
		for (Operator operator : operators) {
			operatorDTOs.add(convertOperatorToOperatorDTO(operator,convertCriteria));
		}
		
		return operatorDTOs;

	}
	
	public OperatorDTO convertOperatorToOperatorDTO(Operator operator, OperatorConvertCriteriaDTO convertCriteria) {
		
		OperatorDTO operatorDTO = new OperatorDTO();

		operatorDTO.setOperatorId(operator.getOperatorId());

		operatorDTO.setName(operator.getName());

		operatorDTO.setProfile(operator.getProfile());
		
		return operatorDTO;
	}

	public ResultDTO updateOperator(OperatorDTO operatorDTO, RequestDTO requestDTO) {
		
		Operator operator = operatorDao.getById(operatorDTO.getOperatorId());
		
		operator.setOperatorId(ControllerUtils.setValue(operator.getOperatorId(), operatorDTO.getOperatorId()));
		
		operator.setName(ControllerUtils.setValue(operator.getName(), operatorDTO.getName()));
		
		operator.setProfile(ControllerUtils.setValue(operator.getProfile(), operatorDTO.getProfile()));

        operator = operatorDao.save(operator);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public OperatorDTO getOperatorDTOById(Integer operatorId) {
	
		Operator operator = operatorDao.getById(operatorId);
		
		OperatorConvertCriteriaDTO convertCriteria = new OperatorConvertCriteriaDTO();
		return(this.convertOperatorToOperatorDTO(operator,convertCriteria));
	}

}
