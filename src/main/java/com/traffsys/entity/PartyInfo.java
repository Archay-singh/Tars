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
@Table(name = "party_info")
public class PartyInfo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer partyInfo_id;

	private int passenger_no;

	private int passenger_injured_no;

	private String injury_type;

	private String driver_name;

	private Long driver_contact_no;

	private String address_proof_id;

	private String insurance_id;

	private String vehicle_no;

}
