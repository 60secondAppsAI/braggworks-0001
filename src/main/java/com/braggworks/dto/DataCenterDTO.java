package com.braggworks.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class DataCenterDTO {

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
