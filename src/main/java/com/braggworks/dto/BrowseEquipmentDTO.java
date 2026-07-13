package com.braggworks.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseEquipmentDTO {

	private Integer ownerId;

	private Integer equipmentId;

	private Integer equipmentStatus;
	
	private Integer nextOrPrevious;
}

