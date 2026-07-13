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
@Table(name="floorplans")
@Getter @Setter @NoArgsConstructor
public class Floorplan {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="floorplan_id")
	private Integer floorplanId;
    
  	@Column(name="facility_selector")
	private String facilitySelector;
    
  	@Column(name="floor_room_selector")
	private String floorRoomSelector;
    
  	@Column(name="equipment_rows")
	private int equipmentRows;
    

}
