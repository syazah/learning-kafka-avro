package org.syazah.avro.consumer;

import com.syazah.avro.Employee;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaAvroConsumer {

    @KafkaListener(topics = "${topic.name}")
    public void read(ConsumerRecord<String, Employee> record) {
        String key = record.key();
        Employee value = record.value();

        log.info("Received message: " + value + ", key: " + key.toString());
    }
}
