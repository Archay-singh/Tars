package com.traffsys.entity;
import java.util.Set;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import com.traffsys.appConstant.Module;

@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@Entity
@Table(name = "app_configuration")
public class AppConfiguration {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@EqualsAndHashCode.Include
	@Column(name = "module", nullable = false, length = 15)
	@Enumerated(EnumType.STRING)
	private Module module;
	
	@EqualsAndHashCode.Include
	@Column(name = "config_key", unique = true, nullable = false, length = 25)
	private String configKey;
	
	@EqualsAndHashCode.Include
	@ElementCollection(targetClass = String.class, fetch = FetchType.EAGER)
	@CollectionTable(name = "app_config_value", joinColumns = @JoinColumn(name = "id"))
	private Set<String> configValue;
	
	@Column(name = "description", length = 50)
	private String description;
	

	private boolean active;
	
}
