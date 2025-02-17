package ro.tuc.ds2020.services;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import ro.tuc.ds2020.entities.DeviceInfo;
import ro.tuc.ds2020.entities.Sensors;
import ro.tuc.ds2020.repositories.DeviceInfoRepository;
import ro.tuc.ds2020.repositories.MessageRepository;


import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class MessageListenerService {

    @Autowired
    private MessageRepository messageRepository;

    @Autowired
    private DeviceInfoRepository deviceInfoRepository;

    /**
     * This method will listen for messages from the RabbitMQ queue and process them.
     * The `@RabbitListener` listens to the queue named "csv_data_queue".
     */
    @RabbitListener(queues = "csv_data_queue")
    public void listenToQueue(String message) {
        try {

            JsonObject jsonMessage = JsonParser.parseString(message).getAsJsonObject();
            String timestamp = jsonMessage.get("timestamp").getAsString();
            String deviceId = jsonMessage.get("device_id").getAsString();
            String measurementValue = jsonMessage.get("measurement_value").getAsString();

            Timestamp timestampObj = Timestamp.valueOf(LocalDateTime.parse(timestamp, DateTimeFormatter.ISO_LOCAL_DATE_TIME));


            Sensors sensors = new Sensors(timestampObj,deviceInfoRepository.getOne(Integer.parseInt(deviceId)), new java.math.BigDecimal(measurementValue));

            messageRepository.save(sensors);
            System.out.println("Message stored in database: " + sensors);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Sensors> getSensors(){
        return messageRepository.findAll();

    }
}
