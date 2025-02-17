package ro.tuc.ds2020.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ro.tuc.ds2020.entities.DeviceInfo;
import ro.tuc.ds2020.services.DeviceInfoService;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(value = "/devices")
public class DeviceInfoController {
    private DeviceInfoService deviceService;
    @Autowired
    private DeviceInfoController(DeviceInfoService deviceService){ this.deviceService = deviceService;}
    @GetMapping()
    public ResponseEntity<List<DeviceInfo>> getAllDevices() {
        List<DeviceInfo> devices = deviceService.findAllDevices();
        return new ResponseEntity<>(devices, HttpStatus.OK);
    }

}