package com.traffsys.entity.stats;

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

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "accidenttype_wstats")
public class AccidentTypeWeeklyStats {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	private long wid;//TempTarsWeeklyStats id

	private int accidentTypeId;

	private String name;//Accident type name

	private int totalRecord;

	private Double percentage;

	private String color;

}
