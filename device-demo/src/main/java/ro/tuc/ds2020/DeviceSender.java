package ro.tuc.ds2020;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ro.tuc.ds2020.dtos.DeviceDTO;

import java.util.List;


@Service
public class DeviceSender {

    private final RabbitTemplate rabbitTemplate;


    public DeviceSender(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendDevices(DeviceDTO devices) {
            rabbitTemplate.convertAndSend(RabbitConfig.DEVICE_QUEUE, devices);
            System.out.println("Sent  devices");
    }
}
