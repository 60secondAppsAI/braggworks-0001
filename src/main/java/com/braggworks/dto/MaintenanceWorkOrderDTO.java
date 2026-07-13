package com.braggworks.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class MaintenanceWorkOrderDTO {

	private Integer maintenanceWorkOrderId;

	private Date scheduledDate;

	private Date completionDate;

	private String technicianName;

	private String priority;

	private String status;






}
