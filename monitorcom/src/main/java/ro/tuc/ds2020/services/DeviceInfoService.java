package ro.tuc.ds2020.services;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ro.tuc.ds2020.entities.DeviceInfo;
import ro.tuc.ds2020.repositories.DeviceInfoRepository;

import java.util.List;

@Service
public class DeviceInfoService {
    private final DeviceInfoRepository deviceInfoRepository;
    private final ObjectMapper objectMapper;
    @Autowired
    public DeviceInfoService(DeviceInfoRepository deviceInfoRepository) {
        this.deviceInfoRepository = deviceInfoRepository;
        this.objectMapper = new ObjectMapper();
    }
    public List<DeviceInfo> findAllDevices() {
        return deviceInfoRepository.findAll();
    }
    @RabbitListener(queues = "device_info_queue")
    public void handleMessage(String message) {
        try {
            JsonNode jsonNode = objectMapper.readTree(message);

            if (jsonNode.isObject()) {
                JsonNode userIdNode = jsonNode.get("userId");
                JsonNode idNode = jsonNode.get("id");
                JsonNode maxHourlyConsumptionNode = jsonNode.get("maxHourlyConsumption");


                DeviceInfo device = new DeviceInfo();
                device.setUserId(userIdNode.asInt());
                device.setId(idNode.asInt());
                device.setMaxHourlyConsumption(maxHourlyConsumptionNode.asDouble());
                deviceInfoRepository.save(device);

                String prettyDeviceJson = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(device);
                System.out.println("Received single device message: \n" + prettyDeviceJson);


            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
