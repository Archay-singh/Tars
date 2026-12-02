package com.traffsys.entity;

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
@Table(name = "viewer_info")
public class ViewerInfo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer viewer_id;

	private String viewer_name;

	private Long viewer_contact_no;

	private String viewer_address;

}
