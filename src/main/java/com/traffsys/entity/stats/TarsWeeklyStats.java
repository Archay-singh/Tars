package com.traffsys.entity.stats;

import java.util.List;

import org.hibernate.annotations.ColumnDefault;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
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
@Table(name = "tars_weekly_stats")
public class TarsWeeklyStats {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long wid;

	@ColumnDefault("null")
	private String weekRange;

	@ColumnDefault("null")
	private Integer year;

	@ColumnDefault("null")
	private Integer totalCount;

	@Transient
	List<AccidentTypeWeeklyStats> mAccidentType;

	@Transient
	List<AreaTypeWeeklyStats> mAreaType;

	@Transient
	List<RoadFeatureWeeklyStats> mRoadFeature;

	@Transient
	List<RoadTypeWeeklyStats> mRoadType;

	@Transient
	List<WeatherTypeWeeklyStats> mWeatherType;

}
