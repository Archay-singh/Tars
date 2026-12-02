package com.traffsys.entity.stats;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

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
@Table(name = "tars_daily_stats")
public class TarsDailyStats {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long did;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "Asia/Kolkata")
    private LocalDate recordDate;

    private int totalCount;

    @Transient
    List<AccidentTypeDailyStats> mAccidentType;

    @Transient
    List<AreaTypeDailyStats> mAreaType;

    @Transient
    List<RoadFeatureDailyStats> mRoadFeature;

    @Transient
    List<RoadTypeDailyStats> mRoadType;

    @Transient
    List<WeatherTypeDailyStats> mWeatherType;

}
