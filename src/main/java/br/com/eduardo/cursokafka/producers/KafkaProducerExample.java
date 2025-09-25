package br.com.eduardo.cursokafka.producers;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.clients.producer.RecordMetadata;

import br.com.eduardo.cursokafka.configuration.PropertyConfiguration;

import java.util.Properties;
import java.util.concurrent.ExecutionException;

/**
 * 
 * @author eduardooliveira
 *
 */

public class KafkaProducerExample {
	
    private static final String TOPIC_NAME = "my-first-topic";

	public static void main(String[] args) throws ExecutionException, InterruptedException {
        Properties props = PropertyConfiguration.getConfigurationProducer("org.apache.kafka.common.serialization.StringSerializer");
        
        try (KafkaProducer<String, String> producer = new KafkaProducer<>(props)) {
            for (int i = 1; i <= 5; i++) {
                String key = "key-" + i;
                String value = "message-" + i;

                ProducerRecord<String, String> record = new ProducerRecord<>(TOPIC_NAME, key, value);

                RecordMetadata metadata = producer.send(record).get(); // síncrono para ver retorno
                System.out.printf("Sent record(key=%s value=%s) meta(partition=%d, offset=%d)%n",
                        record.key(), record.value(), metadata.partition(), metadata.offset());
            }
        }
    }
}