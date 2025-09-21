package lab.azure.springbootmcpserver.handlers;

import com.fasterxml.jackson.databind.JsonNode;

public interface McpMessageHandler {

	void handleMessage(JsonNode request, JsonNode idNode);
}
