package br.com.eduardo.cursokafka.serializers;

import org.apache.kafka.common.serialization.Serializer;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.eduardo.cursokafka.beans.PaymentBean;

/**
 * 
 * @author eduardooliveira
 *
 */

public class PaymentSerializer implements Serializer<PaymentBean> {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public byte[] serialize(String topic, PaymentBean pagamento) {
        try {
            return objectMapper.writeValueAsBytes(pagamento);
        } catch (Exception e) {
            throw new RuntimeException("Erro for Serialize Payment", e);
        }
    }
}
