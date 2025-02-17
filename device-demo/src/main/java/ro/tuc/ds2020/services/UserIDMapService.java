package ro.tuc.ds2020.services;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ro.tuc.ds2020.dtos.MapInfo;
import ro.tuc.ds2020.entities.Device;
import ro.tuc.ds2020.entities.UserIDMap;
import ro.tuc.ds2020.repositories.DeviceRepository;
import ro.tuc.ds2020.repositories.UserIDMapRepository;

import java.util.Optional;

@Service
public class UserIDMapService {

    private static final Logger LOGGER = LoggerFactory.getLogger(DeviceService.class);
    @Autowired
    private UserIDMapRepository userIDMapRepository;
    @Autowired
    private DeviceRepository deviceRepository;

    // Create or Insert
    public UserIDMap createUserIDMap(UserIDMap userIDMap) {
        return userIDMapRepository.save(userIDMap);
    }

    // Get by ID
    public Optional<UserIDMap> getUserIDMapById(int id) {
        return userIDMapRepository.findById(id);
    }

    // Update
    public Device updateUserIDMap(MapInfo mapInfo) {
        if (userIDMapRepository.existsById(mapInfo.getUserId())) {
            UserIDMap userIDMap = userIDMapRepository.findById(mapInfo.getUserId()).orElse(null);
            Device device = deviceRepository.findById(mapInfo.getDeviceId()).get();
            device.setUserId(userIDMap);  // Ensure the ID remains the same for the update
            LOGGER.info("Updating userIDMap");
            return deviceRepository.save(device);
        } else {
            throw new RuntimeException("UserIDMap not found with ID: " + mapInfo.getUserId());
        }
    }

    // Delete
    public void deleteUserIDMap(int id) {
        if (userIDMapRepository.existsById(id)) {
            deviceRepository.findByUserId(new UserIDMap(id)).forEach(device -> {
                device.setUserId(null);
                deviceRepository.save(device);
            });
            userIDMapRepository.deleteById(id);
        } else {
            throw new RuntimeException("UserIDMap not found with ID: " + id);
        }
    }

    // Get All Users
    public Iterable<UserIDMap> getAllUserIDMaps() {
        return userIDMapRepository.findAll();
    }
}
