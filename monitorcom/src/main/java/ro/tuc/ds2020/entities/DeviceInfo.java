package ro.tuc.ds2020.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="devices")
public class DeviceInfo {

    public DeviceInfo() {

    }

    public int getId() {
        return id;
    }

    public DeviceInfo(int id, int userId, double maxHourlyConsumption) {
        this.id = id;
        this.userId = userId;
        this.maxHourlyConsumption = maxHourlyConsumption;
    }
    public DeviceInfo( int userId, double maxHourlyConsumption) {

        this.userId = userId;
        this.maxHourlyConsumption = maxHourlyConsumption;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
    @Column(name="maxHourlyConsumption")
    private double maxHourlyConsumption;

    public double getMaxHourlyConsumption() {
        return maxHourlyConsumption;
    }

    public void setMaxHourlyConsumption(double maxHourlyConsumption) {
        this.maxHourlyConsumption = maxHourlyConsumption;
    }

    @Id
    @Column(name = "id")
    private int id;

    @Column(name = "userId")
    private int userId;
}