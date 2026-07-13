package com.braggworks.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class MaintenanceWorkOrderSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer maintenanceWorkOrderId;
	
	private Date scheduledDate;
	
	private Date completionDate;
	
	private String technicianName;
	
	private String priority;
	
	private String status;
	
}
