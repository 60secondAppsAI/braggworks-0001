package com.braggworks.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseOperatorDTO {

	private Integer ownerId;

	private Integer operatorId;

	private Integer operatorStatus;
	
	private Integer nextOrPrevious;
}

