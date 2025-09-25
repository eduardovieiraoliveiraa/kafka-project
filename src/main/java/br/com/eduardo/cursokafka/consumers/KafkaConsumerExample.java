package br.com.eduardo.cursokafka.consumers;

import java.time.Duration;
import java.util.Collections;
import java.util.Properties;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;

import br.com.eduardo.cursokafka.configuration.PropertyConfiguration;

public class KafkaConsumerExample {
    private static final String TOPIC_NAME = "my-first-topic";
	private static final String DESERIALIZER_CLASS = "org.apache.kafka.common.serialization.StringDeserializer";
	private static final String MY_CONSUMER_GROUP = "my-consumer-group";

	public static void main(String[] args) {
        Properties props = PropertyConfiguration.getConfigurationConsumer(MY_CONSUMER_GROUP, DESERIALIZER_CLASS);
        try (KafkaConsumer<String, String> consumer = new KafkaConsumer<>(props)) {
            consumer.subscribe(Collections.singletonList(TOPIC_NAME));

            System.out.println("Consumer iniciado...");

            while (true) {
                ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(1000));

                for (ConsumerRecord<String, String> record : records) {
                    System.out.printf("Received record(key=%s value=%s partition=%d offset=%d)%n",
                            record.key(), record.value(), record.partition(), record.offset());
                }
            }
        }
    }
}
