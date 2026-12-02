package com.traffsys.entity;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;

@Accessors(chain = true)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "auto_incident")
public class AutoIncidentModel {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long aid;

	private double latitude;
	private double longitude;

	@Column(length = 3)
	private Integer incidentType;

	@Column(length = 12)
	private String vClass;

	@Column(length = 3)
	private int vSpeed;

	@Column(length = 5)
	private String vLane;

	@Column(unique = true)
	private long incidentId;

	private String zone;

	@Column(length = 3)
	private int objectId;

	private String radarID;

	private double vehicleLength;

	@Column(length = 2)
	private int verified;

	@Column(length = 2)
	private int isAccident;

	@Column(name = "entry_timestamp")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Kolkata")
	private LocalDateTime entryTimeStamp;

}
