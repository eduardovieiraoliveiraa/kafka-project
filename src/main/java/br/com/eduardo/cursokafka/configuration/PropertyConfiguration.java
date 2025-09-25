package br.com.eduardo.cursokafka.configuration;

import java.util.Properties;

import br.com.eduardo.cursokafka.deserializers.PaymentDeserializer;

/**
 * 
 * @author eduardooliveira
 *
 */

public class PropertyConfiguration {
	
	private static final String BROKER_ADDRESS = "localhost:9092";

	public static Properties getConfigurationConsumer(String groupId, String deserializer) {
        Properties props = new Properties();
        props.put("bootstrap.servers", BROKER_ADDRESS); // endereço do broker
        props.put("group.id", groupId);
        props.put("key.deserializer", deserializer);
        props.put("value.deserializer", PaymentDeserializer.class.getName());
        props.put("auto.offset.reset", "earliest");
        //Define o que o consumidor deve fazer se não houver um offset salvo para o grupo ou se o offset atual não existir mais.
        //"earliest" → começa do início do tópico.
        //"latest" → começa somente das mensagens novas que chegarem após o consumidor se conectar.
        //"none" → lança uma exceção se não houver offset disponível.
        
        return props;
	}
	
	public static Properties getConfigurationProducer(String serializer) {
		Properties props = new Properties();
		props.put("bootstrap.servers", BROKER_ADDRESS);
		props.put("key.serializer", "org.apache.kafka.common.serialization.StringSerializer");
		props.put("value.serializer", serializer);

		return props;
	}
}
