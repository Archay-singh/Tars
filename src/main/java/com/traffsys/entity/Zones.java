package com.traffsys.entity;

import jakarta.persistence.Column;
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
@Table(name = "m_zone")
public class Zones {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long zid;

    @Column(name = "zname", unique = true, length = 20)
    private String zname;
}
