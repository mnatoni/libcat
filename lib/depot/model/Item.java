package org.lsd.libcat.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;


@Entity
@Table(name = "Items")
@Getter
@Setter
public class Item {

    @Id
    @Column(nullable = false, updatable = false, length = 16)
    private String oid;

    @Column(nullable = false, length = 32)
    private String owner;

    @Column(nullable = false)
    private OffsetDateTime cts;

    @Column
    private OffsetDateTime published;

    @Column(nullable = false, length = 512)
    private String title;

    @Column(nullable = false)
    private Boolean medium;

    @Column(length = 2)
    private String language;

    @Column(length = 16)
    private String position;

    @Column(length = 64)
    private String lender;

    @Column(nullable = false)
    private Boolean active;

    @Column
    private String metadata;

    @Column
    private String image;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "name_id", nullable = false)
    private Catalog name;

    @OneToMany(mappedBy = "item")
    private Set<HoldersForItem> itemHoldersForItems = new HashSet<>();

    @OneToMany(mappedBy = "item")
    private Set<Loan> itemLoans = new HashSet<>();

}
