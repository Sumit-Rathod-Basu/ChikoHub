package kafakproducer.producer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import kafakproducer.producer.Service.KafkaService;
import org.springframework.web.bind.annotation.PostMapping;



@RestController
@RequestMapping("/kafka")
public class KafakCntroller {

    @Autowired
    private KafkaService kafkaService;
     
    @PostMapping("/produce")
    public String postMeth(  @RequestParam String key,  @RequestParam String message) {
        kafkaService.sendMessage("itr", key, message);
       for(int i = 0; i < 10; i++) {
        kafkaService.sendMessage("itr", "key :" + i, "message :" + i);
      //  System.out.println("Message sent to topic: itr with key: " + i + " and message: "  + i);
    }
        return "Message sent successfully";
    }
        //TODO: process POST request
    }
    
      

