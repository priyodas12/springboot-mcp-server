package lab.azure.springbootmcpserver.dispatcher;

import java.util.LinkedHashMap;
import java.util.Map;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import lab.azure.springbootmcpserver.handlers.McpMessageHandler;

public class McpRequestDispatcher {

	private final Map<String, McpMessageHandler> handlers = new LinkedHashMap<>();
	private final McpResponseWriter mcpResponseWriter;
	private final ObjectMapper objectMapper;

	public McpRequestDispatcher(McpResponseWriter mcpResponseWriter, ObjectMapper objectMapper) {
		this.mcpResponseWriter = mcpResponseWriter;
		this.objectMapper = objectMapper;
	}

	public void registerHandler(String method, McpMessageHandler mcpMessageHandler) {
		handlers.put(method, mcpMessageHandler);
	}

	public void handle(String rawMessage) {
		try {
			JsonNode request = objectMapper.readTree(rawMessage);
			String method = request.get("method").asText();
			JsonNode idNode = request.get("id");
			if (method == null || !handlers.containsKey(method)) {
				mcpResponseWriter.writeError(idNode, 40001, "UNKNOWN_METHOD");
			}
			handlers.get(method).handleMessage(request, idNode);
		} catch (Exception e) {
			mcpResponseWriter.writeError(null, 40002, "Parse Error: " + e.getMessage());
		}
	}
}
