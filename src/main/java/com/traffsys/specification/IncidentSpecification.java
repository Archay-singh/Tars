package com.traffsys.specification;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.traffsys.dto.IncidentFilterReqDto;
import com.traffsys.entity.Incident;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;

public class IncidentSpecification {

	private IncidentSpecification() {
		super();
	}

	public static Specification<Incident> byFilter(IncidentFilterReqDto filter) {

		return (root, query, cb) -> {

			List<Predicate> preds = new ArrayList<>();

			if (filter.getIncidentNo() != null && !filter.getIncidentNo().isBlank()) {

				preds.add(cb.like(cb.upper(root.get("incidentNo")), "%" + filter.getIncidentNo().toUpperCase() + "%"));
			}

			// DateTime Filter
			if (filter.getFromDate() != null && filter.getToDate() != null) {

				preds.add(cb.between(root.get("incidentTimeStamp"), filter.getFromDate(), filter.getToDate()));

			} else if (filter.getFromDate() != null) {

				preds.add(cb.greaterThanOrEqualTo(root.get("incidentTimeStamp"), filter.getFromDate()));

			} else if (filter.getToDate() != null) {

				preds.add(cb.lessThanOrEqualTo(root.get("incidentTimeStamp"), filter.getToDate()));
			}

			// Date Filter
			if (filter.getFrom() != null) {

				LocalDateTime fromDateTime = filter.getFrom().atStartOfDay();

				preds.add(cb.greaterThanOrEqualTo(root.get("incidentTimeStamp"), fromDateTime));
			}

			if (filter.getTo() != null) {

				LocalDateTime toDateTime = filter.getTo().plusDays(1).atStartOfDay();

				preds.add(cb.lessThan(root.get("incidentTimeStamp"), toDateTime));
			}

			// Road Type Filter
			if (filter.getRoadType() != null && !filter.getRoadType().isBlank()) {

				Join<Object, Object> roadJoin = root.join("mRoadType", JoinType.LEFT);

				preds.add(cb.like(cb.upper(roadJoin.get("roadType")), "%" + filter.getRoadType().toUpperCase() + "%"));
			}

			// Area Type Filter
			if (filter.getAreaType() != null && !filter.getAreaType().isBlank()) {

				Join<Object, Object> areaJoin = root.join("mAreaType", JoinType.LEFT);

				preds.add(cb.like(cb.upper(areaJoin.get("areaType")), "%" + filter.getAreaType().toUpperCase() + "%"));
			}

			// Road Feature Filter
			if (filter.getRoadFeature() != null && !filter.getRoadFeature().isBlank()) {

				Join<Object, Object> featureJoin = root.join("mRoadFeature", JoinType.LEFT);

				preds.add(cb.like(cb.upper(featureJoin.get("roadFeature")),
						"%" + filter.getRoadFeature().toUpperCase() + "%"));
			}

			// Weather Type Filter
			if (filter.getWeatherType() != null && !filter.getWeatherType().isBlank()) {

				Join<Object, Object> weatherJoin = root.join("mWeatherType", JoinType.LEFT);

				preds.add(cb.like(cb.upper(weatherJoin.get("weatherType")),
						"%" + filter.getWeatherType().toUpperCase() + "%"));
			}

			// Injury Type Filter
			if (filter.getInjuryType() != null && !filter.getInjuryType().isBlank()) {

				Join<Object, Object> partyJoin = root.join("mPartyInfo", JoinType.LEFT);

				preds.add(cb.like(cb.upper(partyJoin.get("injury_type")),
						"%" + filter.getInjuryType().toUpperCase() + "%"));
			}

			return cb.and(preds.toArray(new Predicate[0]));
		};
	}
}
