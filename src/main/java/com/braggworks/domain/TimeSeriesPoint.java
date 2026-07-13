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
@Table(name="time_series_points")
@Getter @Setter @NoArgsConstructor
public class TimeSeriesPoint {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="time_series_point_id")
	private Integer timeSeriesPointId;
    
  	@Column(name="time")
	private Date time;
    
  	@Column(name="metric_value")
	private double metricValue;
    

}
