package com.braggworks.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseDataCenterDTO {

	private Integer ownerId;

	private Integer dataCenterId;

	private Integer dataCenterStatus;
	
	private Integer nextOrPrevious;
}

