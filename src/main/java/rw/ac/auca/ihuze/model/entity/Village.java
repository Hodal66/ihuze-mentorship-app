package rw.ac.auca.ihuze.model.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "villages")
public class Village {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "village_code", unique = true, nullable = false)
    private String villageCode;

    @Column(name = "village_name", nullable = false)
    private String villageName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cell_id", nullable = false)
    private Cell cell;

    @OneToMany(mappedBy = "village", fetch = FetchType.LAZY)
    private List<User> users = new ArrayList<>();

    // Constructors
    public Village() {}

    public Village(String villageCode, String villageName, Cell cell) {
        this.villageCode = villageCode;
        this.villageName = villageName;
        this.cell = cell;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getVillageCode() { return villageCode; }
    public void setVillageCode(String villageCode) { this.villageCode = villageCode; }

    public String getVillageName() { return villageName; }
    public void setVillageName(String villageName) { this.villageName = villageName; }

    public Cell getCell() { return cell; }
    public void setCell(Cell cell) { this.cell = cell; }

    public List<User> getUsers() { return users; }
    public void setUsers(List<User> users) { this.users = users; }
}