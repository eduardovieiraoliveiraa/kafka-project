package br.com.eduardo.cursokafka.producers;

import java.math.BigDecimal;
import java.util.Properties;
import java.util.UUID;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;

import br.com.eduardo.cursokafka.beans.PaymentBean;
import br.com.eduardo.cursokafka.configuration.PropertyConfiguration;
import br.com.eduardo.cursokafka.serializers.PaymentSerializer;

/**
 * 
 * @author eduardooliveira
 *
 */

public class KafkaPagamentoProducer {
	
    private static final String SERIALIZER_CLASS = PaymentSerializer.class.getName();
	private static final String TOPIC_NAME = "payment-topic";

	public static void main(String[] args) {
        Properties props = PropertyConfiguration.getConfigurationProducer(SERIALIZER_CLASS);

        try (KafkaProducer<String, PaymentBean> producer = new KafkaProducer<>(props)) {
            PaymentBean PagamentoBean = new PaymentBean(
                    UUID.randomUUID().toString(),
                    new BigDecimal("700"),
                    "PIX"
            );

            ProducerRecord<String, PaymentBean> record =
                    new ProducerRecord<>(TOPIC_NAME, PagamentoBean.getId(), PagamentoBean);

            producer.send(record, (metadata, exception) -> {
                if (exception == null) {
                    System.out.printf("Payment send: %s | Partition=%d Offset=%d%n",
                            PagamentoBean, metadata.partition(), metadata.offset());
                } else {
                    exception.printStackTrace();
                }
            });
        }
    }
}
