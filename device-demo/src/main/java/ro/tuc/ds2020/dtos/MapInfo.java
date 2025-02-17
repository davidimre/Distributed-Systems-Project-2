package ro.tuc.ds2020.dtos;

public class MapInfo {

    private int userId;
    private int deviceId;

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public MapInfo(int userId, int deviceId) {
        this.userId = userId;
        this.deviceId = deviceId;
    }

    public int getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(int deviceId) {
        this.deviceId = deviceId;
    }
}
