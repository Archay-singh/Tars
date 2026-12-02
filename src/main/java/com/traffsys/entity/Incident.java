package com.traffsys.entity;
import java.time.LocalDateTime;
import java.util.Set;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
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
@Table(name = "incident")
@JsonIgnoreProperties({ "mPhotoList" })
public class Incident {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long incident_id;

	@Column(name = "incident_no", nullable = false, unique = true)
	private String incidentNo;

	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "weather_id_fk")
	private MasterWeather mWeatherType;

	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "roadtype_id_fk")
	private MasterRoadType mRoadType;

	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "areatype_id_fk")
	private MasterAreaType mAreaType;

	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "roadfeature_id_fk")
	private MasterRoadFeature mRoadFeature;

	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "accidenttype_id_fk")
	private MasterAccidentType mAccidentType;

	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "crashtype_id_fk")
	private MasterCrashType mCrashType;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Kolkata")
	private LocalDateTime timestamp;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Kolkata")
	private LocalDateTime incidentTimeStamp;

	private String isHospitalized;

	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "location_id_fk")
	private IncidentLocation mLocation;

	@ElementCollection
	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinTable(name = "trans_incident_party_info", joinColumns = {
			@JoinColumn(name = "incident_id") }, inverseJoinColumns = { @JoinColumn(name = "party_info_id") })
	private Set<PartyInfo> mPartyInfo;

	@ElementCollection
	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinTable(name = "trans_incident_viewer", joinColumns = {
			@JoinColumn(name = "incident_id") }, inverseJoinColumns = { @JoinColumn(name = "viewer_id") })
	private Set<ViewerInfo> mViewerInfo;

	@ElementCollection
	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinTable(name = "trans_incident_cause", joinColumns = {
			@JoinColumn(name = "incident_id") }, inverseJoinColumns = { @JoinColumn(name = "id") })
	private Set<Causes> mCauses;

}