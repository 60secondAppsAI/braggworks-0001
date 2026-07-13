package com.braggworks.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;

@Entity
@Table(name="data_centers")
@Getter @Setter @NoArgsConstructor
public class DataCenter {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="data_center_id")
	private Integer dataCenterId;
    
  	@Column(name="name")
	private String name;
    
  	@Column(name="facility_code")
	private String facilityCode;
    
  	@Column(name="geo_coordinates")
	private String geoCoordinates;
    
  	@Column(name="local_time_zone")
	private String localTimeZone;
    
  	@Column(name="operational_status")
	private String operationalStatus;
    
  	@Column(name="facility_tier")
	private int facilityTier;
    
  	@Column(name="capacity_utilization")
	private double capacityUtilization;
    
  	@Column(name="rack_count")
	private int rackCount;
    
  	@Column(name="server_count")
	private int serverCount;
    
  	@Column(name="network_device_count")
	private int networkDeviceCount;
    
  	@Column(name="storage_device_count")
	private int storageDeviceCount;
    
  	@Column(name="power_usage")
	private double powerUsage;
    
  	@Column(name="current_p_u_e")
	private double currentPUE;
    
  	@Column(name="temperature")
	private double temperature;
    
  	@Column(name="humidity")
	private double humidity;
    
  	@Column(name="cooling_load")
	private double coolingLoad;
    
  	@Column(name="network_throughput")
	private double networkThroughput;
    
  	@Column(name="active_alert_count")
	private int activeAlertCount;
    
  	@Column(name="uptime_percentage")
	private double uptimePercentage;
    
  	@Column(name="facility_manager")
	private String facilityManager;
    
  	@Column(name="last_inspection_date")
	private Date lastInspectionDate;
    

}
