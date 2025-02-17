package ro.tuc.ds2020.entities;

import javax.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;

@Entity
@Table(name="sensors")

public class Sensors {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;


   @ManyToOne(fetch = FetchType.EAGER)
   @JoinColumn(name = "device_id", referencedColumnName = "id", nullable = false)
   private DeviceInfo device;

    @Column(name = "hourly_consumption", nullable = false)
    private BigDecimal hourly_consumption;

    public Sensors() {

    }

    public Sensors(Timestamp timestampObj, DeviceInfo deviceId, BigDecimal bigDecimal) {
        this.timestamp=timestampObj;
        this.device = deviceId;
        this.hourly_consumption = bigDecimal;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public DeviceInfo getDeviceId() {
        return device;
    }

    public Sensors(int id, DeviceInfo deviceId, BigDecimal hourly_consumption, Timestamp timestamp) {
        this.id = id;
        this.device = deviceId;
        this.hourly_consumption = hourly_consumption;
        this.timestamp = timestamp;
    }

    public void setDeviceId(DeviceInfo deviceId) {
        this.device = deviceId;
    }

    public BigDecimal getHourly_consumption() {
        return hourly_consumption;
    }

    public void setHourly_consumption(BigDecimal hourly_consumption) {
        this.hourly_consumption = hourly_consumption;
    }

    public Timestamp getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Timestamp timestamp) {
        this.timestamp = timestamp;
    }

    @Column(name = "timestamp")
    private Timestamp timestamp;
}
