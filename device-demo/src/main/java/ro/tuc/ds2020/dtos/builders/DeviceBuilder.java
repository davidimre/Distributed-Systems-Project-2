package ro.tuc.ds2020.dtos.builders;

import ro.tuc.ds2020.dtos.DeviceDTO;
import ro.tuc.ds2020.dtos.DeviceDetailsDTO;
import ro.tuc.ds2020.entities.Device;

public class DeviceBuilder {

    public static DeviceDTO toDeviceDTO(Device device) {
        if(device.getUserId()==null)
        {
            return new DeviceDTO(device.getId(), device.getDescription(), device.getAddress(), device.getMaxHourlyConsumption());
        }
        return new DeviceDTO(device.getId(), device.getDescription(), device.getAddress(), device.getMaxHourlyConsumption(), device.getUserId().getId());
    }

    public static DeviceDetailsDTO toDeviceDetailsDTO(Device device) {
        return new DeviceDetailsDTO(device.getDescription(), device.getAddress(), device.getMaxHourlyConsumption());
    }

    public static Device toEntity(DeviceDetailsDTO deviceDetailsDTO) {
        return new Device(deviceDetailsDTO.getDescription(), deviceDetailsDTO.getAddress(), deviceDetailsDTO.getMaxHourlyConsumption());
    }
}
