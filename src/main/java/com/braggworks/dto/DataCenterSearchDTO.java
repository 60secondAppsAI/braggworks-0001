package com.braggworks.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class DataCenterSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer dataCenterId;
	
	private String name;
	
	private String facilityCode;
	
	private String geoCoordinates;
	
	private String localTimeZone;
	
	private String operationalStatus;
	
	private int facilityTier;
	
	private double capacityUtilization;
	
	private int rackCount;
	
	private int serverCount;
	
	private int networkDeviceCount;
	
	private int storageDeviceCount;
	
	private double powerUsage;
	
	private double currentPUE;
	
	private double temperature;
	
	private double humidity;
	
	private double coolingLoad;
	
	private double networkThroughput;
	
	private int activeAlertCount;
	
	private double uptimePercentage;
	
	private String facilityManager;
	
	private Date lastInspectionDate;
	
}
