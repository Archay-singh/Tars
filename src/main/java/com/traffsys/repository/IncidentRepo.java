package com.traffsys.repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.traffsys.entity.Incident;
import com.traffsys.projection.AreaWiseProj;
import com.traffsys.projection.IncidentCountCustomProjection;
import com.traffsys.projection.RoadFeatureProj;
import com.traffsys.projection.RoadWiseProj;
import com.traffsys.projection.WeatherTypeProj;



public interface IncidentRepo extends JpaRepository<Incident, Long>, JpaSpecificationExecutor<Incident>  {

	boolean existsByIncidentNo(String incidentNo);

	@Query("""
		    SELECT
		        COALESCE(SUM(CASE
		            WHEN LOWER(a.accidentType) = 'major'
		            THEN 1L ELSE 0L END), 0L) AS major,

		        COALESCE(SUM(CASE
		            WHEN LOWER(a.accidentType) = 'minor'
		            THEN 1L ELSE 0L END), 0L) AS minor,

		        COALESCE(SUM(CASE
		            WHEN LOWER(a.accidentType) = 'fatal'
		            THEN 1L ELSE 0L END), 0L) AS fatal,

		        COALESCE(SUM(CASE
		            WHEN LOWER(a.accidentType) = 'no injury'
		            THEN 1L ELSE 0L END), 0L) AS noInjury

		    FROM Incident i
		    LEFT JOIN i.mAccidentType a

		    WHERE i.timestamp >= :startDate
		      AND i.timestamp < :endDate

		      AND (:roadType IS NULL OR
		           LOWER(i.mRoadType.roadType) = LOWER(:roadType))

		      AND (:roadFeature IS NULL OR
		           LOWER(i.mRoadFeature.roadFeature) = LOWER(:roadFeature))

		      AND (:areaType IS NULL OR
		           LOWER(i.mAreaType.areaType) = LOWER(:areaType))

		      AND (:weatherType IS NULL OR
		           LOWER(i.mWeatherType.weatherType) = LOWER(:weatherType))
		    """)
		IncidentCountCustomProjection getCustomIncidentCount(
		        @Param("startDate") LocalDateTime startDate,
		        @Param("endDate") LocalDateTime endDate,
		        @Param("roadType") String roadType,
		        @Param("roadFeature") String roadFeature,
		        @Param("areaType") String areaType,
		        @Param("weatherType") String weatherType
		);

	@Query("""
		    SELECT
		        ar.areaType AS areaType,

		        SUM(CASE
		            WHEN LOWER(ac.accidentType) = 'major'
		            THEN 1L ELSE 0L
		        END) AS major,

		        SUM(CASE
		            WHEN LOWER(ac.accidentType) = 'minor'
		            THEN 1L ELSE 0L
		        END) AS minor,

		        SUM(CASE
		            WHEN LOWER(ac.accidentType) = 'fatal'
		            THEN 1L ELSE 0L
		        END) AS fatal,

		        SUM(CASE
		            WHEN LOWER(ac.accidentType) = 'no injury'
		            THEN 1L ELSE 0L
		        END) AS noInjury

		    FROM Incident i
		    JOIN i.mAreaType ar
		    JOIN i.mAccidentType ac

		    WHERE (:startDate IS NULL OR i.timestamp >= :startDate)
		      AND (:endDate IS NULL OR i.timestamp < :endDate)

		    GROUP BY ar.areaType
		    ORDER BY ar.areaType
		    """)
		List<AreaWiseProj> getAreaWiseReport(
		        @Param("startDate") LocalDateTime startDate,
		        @Param("endDate") LocalDateTime endDate
		);

	@Query("""
		    SELECT
		        rt.roadType AS roadType,

		        SUM(CASE
		            WHEN LOWER(ac.accidentType) = 'major'
		            THEN 1L ELSE 0L
		        END) AS major,

		        SUM(CASE
		            WHEN LOWER(ac.accidentType) = 'minor'
		            THEN 1L ELSE 0L
		        END) AS minor,

		        SUM(CASE
		            WHEN LOWER(ac.accidentType) = 'fatal'
		            THEN 1L ELSE 0L
		        END) AS fatal,

		        SUM(CASE
		            WHEN LOWER(ac.accidentType) = 'no injury'
		            THEN 1L ELSE 0L
		        END) AS noInjury

		    FROM Incident i
		    JOIN i.mRoadType rt
		    JOIN i.mAccidentType ac

		    WHERE (:startDate IS NULL OR i.timestamp >= :startDate)
		      AND (:endDate IS NULL OR i.timestamp < :endDate)

		    GROUP BY rt.roadType
		    ORDER BY rt.roadType
		    """)
	List<RoadWiseProj> getRoadTypeReport(@Param("startDate") LocalDateTime startDate,
	        @Param("endDate") LocalDateTime endDate);

	
	@Query("""
		    SELECT
		        rf.roadFeature AS roadFeature,

		        SUM(CASE
		            WHEN LOWER(ac.accidentType) = 'major'
		            THEN 1L ELSE 0L
		        END) AS major,

		        SUM(CASE
		            WHEN LOWER(ac.accidentType) = 'minor'
		            THEN 1L ELSE 0L
		        END) AS minor,

		        SUM(CASE
		            WHEN LOWER(ac.accidentType) = 'fatal'
		            THEN 1L ELSE 0L
		        END) AS fatal,

		        SUM(CASE
		            WHEN LOWER(ac.accidentType) = 'no injury'
		            THEN 1L ELSE 0L
		        END) AS noInjury

		    FROM Incident i
		    JOIN i.mRoadFeature rf
		    JOIN i.mAccidentType ac

		    WHERE (:startDate IS NULL OR i.timestamp >= :startDate)
		      AND (:endDate IS NULL OR i.timestamp < :endDate)

		    GROUP BY rf.roadFeature
		    ORDER BY rf.roadFeature
		    """)
	List<RoadFeatureProj> getRoadFeatureReport(@Param("startDate") LocalDateTime startDate,
	        @Param("endDate") LocalDateTime endDate);

	@Query("""
		    SELECT
		        wt.weatherType AS weatherType,

		        SUM(CASE
		            WHEN LOWER(ac.accidentType) = 'major'
		            THEN 1L ELSE 0L
		        END) AS major,

		        SUM(CASE
		            WHEN LOWER(ac.accidentType) = 'minor'
		            THEN 1L ELSE 0L
		        END) AS minor,

		        SUM(CASE
		            WHEN LOWER(ac.accidentType) = 'fatal'
		            THEN 1L ELSE 0L
		        END) AS fatal,

		        SUM(CASE
		            WHEN LOWER(ac.accidentType) = 'no injury'
		            THEN 1L ELSE 0L
		        END) AS noInjury

		    FROM Incident i
		    JOIN i.mWeatherType wt
		    JOIN i.mAccidentType ac

		    WHERE (:startDate IS NULL OR i.timestamp >= :startDate)
		      AND (:endDate IS NULL OR i.timestamp < :endDate)

		    GROUP BY wt.weatherType
		    ORDER BY wt.weatherType
		    """)
	List<WeatherTypeProj> getWeatherTypeReport(@Param("startDate") LocalDateTime startDate,
	        @Param("endDate") LocalDateTime endDate);
}
