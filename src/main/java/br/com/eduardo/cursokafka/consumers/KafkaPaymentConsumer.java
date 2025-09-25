package br.com.eduardo.cursokafka.consumers;

import java.time.Duration;
import java.util.Collections;
import java.util.Properties;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;

import br.com.eduardo.cursokafka.beans.PaymentBean;
import br.com.eduardo.cursokafka.configuration.PropertyConfiguration;
import br.com.eduardo.cursokafka.deserializers.PaymentDeserializer;

/**
 * 
 * @author eduardooliveira
 *
 */

public class KafkaPaymentConsumer {
	
    private static final String TOPIC_NAME = "payment-topic";
	private static final String DESERIALIZER_CLASS = PaymentDeserializer.class.getName();
	private static final String PAGAMENTO_CONSUMER_GROUP = "pagamento-consumer-group";

	public static void main(String[] args) {
        Properties props = PropertyConfiguration.getConfigurationConsumer(PAGAMENTO_CONSUMER_GROUP, DESERIALIZER_CLASS);

        try (KafkaConsumer<String, PaymentBean> consumer = new KafkaConsumer<>(props)) {
            consumer.subscribe(Collections.singletonList(TOPIC_NAME));

            System.out.println("Consumer Waiting for Payments...");

            while (true) {
                ConsumerRecords<String, PaymentBean> records = consumer.poll(Duration.ofMillis(1000));
                for (ConsumerRecord<String, PaymentBean> record : records) {
                    System.out.printf("Payment Received: %s | Partition=%d Offset=%d%n",
                            record.value(), record.partition(), record.offset());
                }
            }
        }
    }
}