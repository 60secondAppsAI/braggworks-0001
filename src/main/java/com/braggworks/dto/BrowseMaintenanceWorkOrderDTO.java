package com.braggworks.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseMaintenanceWorkOrderDTO {

	private Integer ownerId;

	private Integer maintenanceWorkOrderId;

	private Integer maintenanceWorkOrderStatus;
	
	private Integer nextOrPrevious;
}

