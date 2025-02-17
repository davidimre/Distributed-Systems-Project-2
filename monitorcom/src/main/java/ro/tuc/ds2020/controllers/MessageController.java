package ro.tuc.ds2020.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ro.tuc.ds2020.entities.Sensors;
import ro.tuc.ds2020.services.MessageListenerService;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(value = "/message")

public class MessageController {

    private MessageListenerService messageService;
    @Autowired
    public MessageController(MessageListenerService messageService) {
        this.messageService = messageService;
    }

    @GetMapping()
    public ResponseEntity<List<Sensors>> getMessages() {
        return new ResponseEntity<>(messageService.getSensors(), HttpStatus.OK);
    }

}
