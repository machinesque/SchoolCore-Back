package br.com.machinesque.schoolcore.shared.domains;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
public abstract class AuditableEntity {

	@Id
    @GeneratedValue
    private UUID id;
	
    @CreatedDate
	private LocalDateTime createdAt;
	
    @LastModifiedDate
	private LocalDateTime updatedAt;
	
	@CreatedBy
	private UUID createdBy;

	@LastModifiedBy
	private UUID updatedBy;
	
}
