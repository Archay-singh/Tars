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
@Table(name = "roadfeature_dstats")
public class RoadFeatureDailyStats {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	private long did;// TempTarsDailyStats id

	private int roadFeatureId;

	private String name;// road feature name

	private int totalRecord;

	private Integer percentage;

	private String color;

}
