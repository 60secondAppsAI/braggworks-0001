package com.braggworks.dao;

import java.util.List;
import java.util.Date;

import com.braggworks.dao.GenericDAO;
import com.braggworks.domain.MaintenanceWorkOrder;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface MaintenanceWorkOrderDAO extends GenericDAO<MaintenanceWorkOrder, Integer> {
  
	List<MaintenanceWorkOrder> findAll();
	


}

