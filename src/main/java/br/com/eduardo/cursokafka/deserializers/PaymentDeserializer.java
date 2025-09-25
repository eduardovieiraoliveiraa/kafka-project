package br.com.eduardo.cursokafka.deserializers;

import org.apache.kafka.common.serialization.Deserializer;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.eduardo.cursokafka.beans.PaymentBean;

/**
 * 
 * @author eduardooliveira
 *
 */

public class PaymentDeserializer implements Deserializer<PaymentBean> {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public PaymentBean deserialize(String topic, byte[] data) {
        try {
            return objectMapper.readValue(data, PaymentBean.class);
        } catch (Exception e) {
            System.out.println("can't deserialize the message: error: " + e.getMessage());
        }
        
        return null;
    }
}