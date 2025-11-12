package rw.ac.auca.ihuze.model.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "sectors")
public class Sector {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sector_code", unique = true, nullable = false)
    private String sectorCode;

    @Column(name = "sector_name", nullable = false)
    private String sectorName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "district_id", nullable = false)
    private District district;

    @OneToMany(mappedBy = "sector", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Cell> cells = new ArrayList<>();

    // Constructors
    public Sector() {}

    public Sector(String sectorCode, String sectorName, District district) {
        this.sectorCode = sectorCode;
        this.sectorName = sectorName;
        this.district = district;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSectorCode() { return sectorCode; }
    public void setSectorCode(String sectorCode) { this.sectorCode = sectorCode; }

    public String getSectorName() { return sectorName; }
    public void setSectorName(String sectorName) { this.sectorName = sectorName; }

    public District getDistrict() { return district; }
    public void setDistrict(District district) { this.district = district; }

    public List<Cell> getCells() { return cells; }
    public void setCells(List<Cell> cells) { this.cells = cells; }
}