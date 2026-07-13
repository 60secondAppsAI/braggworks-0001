package com.braggworks.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class EquipmentDTO {

	private Integer equipmentId;

	private String assetId;

	private String equipmentName;

	private String equipmentType;

	private String manufacturer;

	private String model;

	private String serialNumber;

	private int room;

	private int rack;

	private int rackUnitPosition;

	private String ipAddress;

	private String operationalStatus;

	private double healthScore;

	private double powerDraw;

	private double temperature;

	private double cpuUtilization;

	private double memoryUtilization;

	private double storageUtilization;

	private double networkUtilization;

	private String firmwareVersion;

	private Date installedDate;

	private Date warrantyExpiration;

	private Date lastMaintenanceDate;

	private Date nextMaintenanceDate;






}
