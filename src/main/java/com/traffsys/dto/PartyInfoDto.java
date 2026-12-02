package com.traffsys.dto;



import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PartyInfoDto {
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
