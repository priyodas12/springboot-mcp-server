package lab.azure.springbootmcpserver.config;

import org.bson.UuidRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

@Configuration
public class MongoDbClientConfig {

	@Value("${spring.datasource.url}")
	private String connectionString;

	@Bean
	public MongoClient mongoClient() {
		MongoClientSettings settings = MongoClientSettings.builder()
				.applyConnectionString(new ConnectionString(connectionString))
				.uuidRepresentation(UuidRepresentation.STANDARD)
				.build();
		return MongoClients.create(settings);
	}

}
