package com.braggworks.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class TimeSeriesPointDTO {

	private Integer timeSeriesPointId;

	private Date time;

	private double metricValue;






}
