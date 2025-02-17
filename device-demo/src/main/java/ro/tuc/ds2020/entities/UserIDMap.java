package ro.tuc.ds2020.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="UserIDMap")

public class UserIDMap {

    public UserIDMap(int id) {
        this.id = id;
    }

    @Id
    @Column(name="id")
    private int id;

    public UserIDMap() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
