package com.traffsys.entity;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.CurrentTimestamp;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonFormat.Shape;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Builder
@EqualsAndHashCode
@ToString
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "audit_log")
public class AuditLog {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
	@Column(length = 30)
	private String action; // LOGIN, CREATE_USER, UPDATE_USER
	
	@Column(length = 100)
	private String message;
	
	@Column(name = "record_id")
	private Long recordId;
	 
    @Column(length = 15,name = "ip_address")
    private String ipAddress;

    @Column(length = 15,name = "action_on")
    private String actionOn;
    
    @Column(name = "action_by")
    private Integer actionBy;
    
    @Column(length = 50,name = "action_by_user")
    private String actionByUser;

   // @CurrentTimestamp
    //(columnDefinition = "TIMESTAMP")
	//@JsonFormat(shape = Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
   // private LocalDateTime createdAt;
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    @JsonFormat(shape = Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

}
