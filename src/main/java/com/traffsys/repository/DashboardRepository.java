package com.traffsys.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.traffsys.entity.Incident;
import com.traffsys.projection.IncidentCharProj;
import com.traffsys.projection.IncidentStatsproj;


public interface DashboardRepository extends JpaRepository<Incident, Long> {

	@Query("""
		    SELECT
		        COUNT(i.incident_id) AS totalAccident,

		        SUM(CASE WHEN LOWER(ac.accidentType) = 'fatal'
		            THEN 1L ELSE 0L END) AS fatal,

		        SUM(CASE WHEN LOWER(ac.accidentType) = 'major'
		            THEN 1L ELSE 0L END) AS major,

		        SUM(CASE WHEN LOWER(ac.accidentType) = 'minor'
		            THEN 1L ELSE 0L END) AS minor,

		        SUM(CASE WHEN LOWER(ac.accidentType) = 'no injury'
		            THEN 1L ELSE 0L END) AS noInjury

		    FROM Incident i
		    LEFT JOIN i.mAccidentType ac
		    WHERE i.timestamp >= :startDate
		      AND i.timestamp < :endDate
		    """)
		IncidentCharProj getIncidentChartByDate(
		    @Param("startDate") LocalDateTime fromDate,
		    @Param("endDate") LocalDateTime toDate
		);

	
    @Query("""
            SELECT COUNT(i.incident_id)
            FROM Incident i
            WHERE i.timestamp >= :startDate
              AND i.timestamp < :endDate
        """)
	Long getTotalIncident(LocalDateTime startDate, LocalDateTime endDate);

	
	  @Query("""
		        SELECT
		            ac.id AS typeId,
		            ac.accidentType AS name,
		            ac.color AS color,
		            COUNT(i.incident_id) AS totalRecord
		        FROM Incident i
		        JOIN i.mAccidentType ac
		        WHERE i.timestamp >= :startDate
		          AND i.timestamp < :endDate
		        GROUP BY ac.id, ac.accidentType, ac.color
		    """)
	List<IncidentStatsproj> getAccidentTypeStats(LocalDateTime startDate, LocalDateTime endDate);

	  
	    @Query("""
	            SELECT
	                a.id AS typeId,
	                a.areaType AS name,
	                a.color AS color,
	                COUNT(i.incident_id) AS totalRecord
	            FROM Incident i
	            JOIN i.mAreaType a
	            WHERE i.timestamp >= :startDate
	              AND i.timestamp < :endDate
	            GROUP BY a.id, a.areaType, a.color
	        """)
	List<IncidentStatsproj> getAreaTypeStats(LocalDateTime startDate, LocalDateTime endDate);

	    
	    @Query("""
	            SELECT
	                rf.id AS typeId,
	                rf.roadFeature AS name,
	                rf.color AS color,
	                COUNT(i.incident_id) AS totalRecord
	            FROM Incident i
	            JOIN i.mRoadFeature rf
	            WHERE i.timestamp >= :startDate
	              AND i.timestamp < :endDate
	            GROUP BY rf.id, rf.roadFeature, rf.color
	        """)
	List<IncidentStatsproj> getRoadFeatureStats(LocalDateTime startDate, LocalDateTime endDate);

	@Query("""
		    SELECT
		        rt.id AS typeId,
		        rt.roadType AS name,
		        rt.color AS color,
		        COUNT(i) AS totalRecord
		    FROM Incident i
		    JOIN i.mRoadType rt
		    WHERE i.timestamp >= :startDate
		      AND i.timestamp < :endDate
		    GROUP BY rt.id, rt.roadType, rt.color
		""")
	List<IncidentStatsproj> getRoadTypeStats(LocalDateTime startDate, LocalDateTime endDate);

	@Query("""
		    SELECT
		        w.id AS typeId,
		        w.weatherType AS name,
		        w.color AS color,
		        COUNT(i) AS totalRecord
		    FROM Incident i
		    JOIN i.mWeatherType w
		    WHERE i.timestamp >= :startDate
		      AND i.timestamp < :endDate
		    GROUP BY w.id, w.weatherType, w.color
		""")
	List<IncidentStatsproj> getWeatherTypeStats(LocalDateTime startDate, LocalDateTime endDate);

}
