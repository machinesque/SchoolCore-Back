package br.com.machinesque.schoolcore.shared.domains;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@MappedSuperclass
@Getter
@Setter
public abstract class SoftDeletableEntity extends AuditableEntity {

	@Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    @Column(name = "deleted_by")
    private UUID deletedBy;

    public boolean isDeleted() {
        return deletedAt != null;
    }

    public void markAsDeleted(UUID userId) {
        if (isDeleted()) {
            return;
        }

        this.deletedAt = LocalDateTime.now();
        this.deletedBy = userId;
    }
	
}
