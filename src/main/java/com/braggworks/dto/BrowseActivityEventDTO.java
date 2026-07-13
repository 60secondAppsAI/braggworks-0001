package com.braggworks.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseActivityEventDTO {

	private Integer ownerId;

	private Integer activityEventId;

	private Integer activityEventStatus;
	
	private Integer nextOrPrevious;
}

