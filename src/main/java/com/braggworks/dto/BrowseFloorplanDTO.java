package com.braggworks.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseFloorplanDTO {

	private Integer ownerId;

	private Integer floorplanId;

	private Integer floorplanStatus;
	
	private Integer nextOrPrevious;
}

