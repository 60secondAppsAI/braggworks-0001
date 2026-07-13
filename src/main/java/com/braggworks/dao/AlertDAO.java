package com.braggworks.dao;

import java.util.List;
import java.util.Date;

import com.braggworks.dao.GenericDAO;
import com.braggworks.domain.Alert;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface AlertDAO extends GenericDAO<Alert, Integer> {
  
	List<Alert> findAll();
	


}

