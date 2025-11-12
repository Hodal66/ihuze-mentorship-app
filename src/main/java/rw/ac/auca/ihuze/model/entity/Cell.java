package rw.ac.auca.ihuze.model.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cells")
public class Cell {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cellName;

    @ManyToOne
    @JoinColumn(name = "sector_id")
    private Sector sector;

    // Constructors
    public Cell() {}

    public Cell(String cellName, Sector sector) {
        this.cellName = cellName;
        this.sector = sector;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCellName() { return cellName; }
    public void setCellName(String cellName) { this.cellName = cellName; }

    public Sector getSector() { return sector; }
    public void setSector(Sector sector) { this.sector = sector; }
}