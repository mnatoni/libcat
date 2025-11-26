package org.lsd.libcat.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;


@Entity
@Table(name = "Tenants")
@Getter
@Setter
public class Tenant {

    @Id
    @Column(nullable = false, updatable = false, length = 32)
    private String username;

    @Column(nullable = false, length = 40)
    private String password;

    @Column(length = 128)
    private String display;

    @Column(nullable = false)
    private OffsetDateTime cts;

    @Column(nullable = false)
    private Boolean active;

    @Column(nullable = false)
    private Boolean admin;

    @OneToMany(mappedBy = "owner")
    private Set<Catalog> ownerCatalogs = new HashSet<>();

}
