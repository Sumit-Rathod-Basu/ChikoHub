package consummer.consumer;

import org.apache.kafka.clients.consumer.ConsumerRecord;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class Kafkalis {
     @KafkaListener(topics = "itr", groupId = "group_id")
     public void consume(ConsumerRecord<String, String> record) {
         System.out.println("Message received: "+ record.value());
     }
}
