package br.edu.kokin.domain;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Objects;

@MappedSuperclass
@Getter
@Setter
public class BaseEntity {

    @Column(updatable = false)
    private LocalDateTime createdAt;

    @Column(insertable = false)
    private LocalDateTime updateAt;

    private boolean isActive;

    @PrePersist
    public void preCreate() {
        this.createdAt = LocalDateTime.now();
        setActive(true);
    }

    @PreUpdate
    public void preUpdate() {
        this.updateAt = LocalDateTime.now();
        if (Objects.isNull(this.isActive)) {
            this.setActive(false);
        }
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }
}
