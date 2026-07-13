package com.braggworks.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseTimeSeriesPointDTO {

	private Integer ownerId;

	private Integer timeSeriesPointId;

	private Integer timeSeriesPointStatus;
	
	private Integer nextOrPrevious;
}

