package kafakproducer.producer.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void sendMessage(String topic, String key ,String message) {
        kafkaTemplate.send(topic, key, message);
        System.out.println("Message sent to topic: " + topic + " with key: " + key + " and message: " + message);
    }

}
