package org.example;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;

public class App {
    private static final String QUEUE_NAME = "csv_data_queue";

    public static void main(String[] args) {
        String deviceId = getDeviceIdFromConfig("config.properties");
        if (deviceId == null) {
            System.err.println("Device ID not found in configuration file. Exiting...");
            System.exit(1);
        }

        String csvFilePath = "sensor.csv";


        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        factory.setPort(5672);
        factory.setUsername("guest");
        factory.setPassword("guest");
        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {

            channel.queueDeclare(QUEUE_NAME, true, false, false, null);
            System.out.println("Connected to RabbitMQ. Sending messages...");

            try (FileReader reader = new FileReader(csvFilePath)) {
                Iterable<CSVRecord> records = CSVFormat.DEFAULT
                        .withHeader()
                        .withSkipHeaderRecord()
                        .parse(reader);

                for (CSVRecord record : records) {
                    String measurementValue = record.get(0);

                    String timestamp = LocalDateTime.now()
                            .format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);

                    String message = String.format("{\"timestamp\": \"%s\", \"device_id\": \"%s\", \"measurement_value\": \"%s\"}",
                            timestamp, deviceId, measurementValue);

                    channel.basicPublish("", QUEUE_NAME, null, message.getBytes());
                    System.out.println("Sent: " + message);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Reads the device ID from a configuration file.
     * @param configFilePath Path to the configuration file.
     * @return Device ID as a string, or null if not found.
     */
    private static String getDeviceIdFromConfig(String configFilePath) {
        Properties properties = new Properties();
        try (FileInputStream fis = new FileInputStream(configFilePath)) {
            properties.load(fis);
            return properties.getProperty("device_id");
        } catch (IOException e) {
            System.err.println("Error reading configuration file: " + e.getMessage());
            return null;
        }
    }
}
