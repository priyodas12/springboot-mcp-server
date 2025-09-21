package lab.azure.springbootmcpserver.jackson;

import java.io.IOException;
import java.util.UUID;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

public class UUIDDeserializer extends JsonDeserializer<UUID> {

	@Override
	public UUID deserialize(JsonParser jsonParser, DeserializationContext deserializationContext)
			throws IOException {
		return UUID.fromString(jsonParser.getValueAsString());
	}
}
