package ro.tuc.ds2020.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ro.tuc.ds2020.dtos.MapInfo;
import ro.tuc.ds2020.entities.Device;
import ro.tuc.ds2020.entities.UserIDMap;
import ro.tuc.ds2020.services.UserIDMapService;

import java.util.Optional;

@RestController
@RequestMapping("/useridmap")
public class UserIDMapController {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserIDMap.class);
    @Autowired
    private UserIDMapService userIDMapService;

    // Create UserIDMap
    @PostMapping
    public ResponseEntity<UserIDMap> createUserIDMap(@RequestBody int userId) {
        UserIDMap createdUser = userIDMapService.createUserIDMap(new UserIDMap(userId));
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    // Get UserIDMap by ID
    @GetMapping("/{id}")
    public ResponseEntity<UserIDMap> getUserIDMapById(@PathVariable int id) {
        Optional<UserIDMap> userIDMap = userIDMapService.getUserIDMapById(id);
        return userIDMap.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Update UserIDMap
    @PostMapping("/link")
    public ResponseEntity<Device> updateUserIDMap(@RequestBody MapInfo mapInfo) {
        try {
            LOGGER.info("Updating UserIDMap");
            Device device = userIDMapService.updateUserIDMap(mapInfo);
            return new ResponseEntity<>(device, HttpStatus.OK);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    // Delete UserIDMap by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserIDMap(@PathVariable int id) {
        try {
            userIDMapService.deleteUserIDMap(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // Get all UserIDMaps
    @GetMapping
    public ResponseEntity<Iterable<UserIDMap>> getAllUserIDMaps() {
        Iterable<UserIDMap> userIDMaps = userIDMapService.getAllUserIDMaps();
        return new ResponseEntity<>(userIDMaps, HttpStatus.OK);
    }

}
