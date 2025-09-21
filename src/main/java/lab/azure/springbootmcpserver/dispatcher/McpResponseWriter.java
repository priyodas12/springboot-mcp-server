package lab.azure.springbootmcpserver.dispatcher;

import java.io.BufferedWriter;
import java.io.IOException;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;


public class McpResponseWriter {

	private final BufferedWriter stdout;
	private final ObjectMapper mapper;

	public McpResponseWriter(BufferedWriter stdout, ObjectMapper mapper) {
		this.stdout = stdout;
		this.mapper = mapper;
	}

	public synchronized void writeError(JsonNode idNode, int code, String message) {
		try {
			ObjectNode resp = mapper.createObjectNode();
			resp.put("jsonrpc", "2.0");
			if (idNode != null) {
				resp.set("id", idNode);
			}
			ObjectNode error = mapper.createObjectNode();
			error.put("code", code);
			error.put("message", message);
			resp.set("error", error);
			writeLine(resp.toString());
		} catch (IOException e) {
			//todo: handle exception
		}
	}

	public synchronized void writeResponse(JsonNode idNode, ObjectNode response) {
		try {
			ObjectNode resp = mapper.createObjectNode();
			resp.put("jsonrpc", "2.0");
			if (idNode != null) {
				resp.set("id", idNode);
			}
			resp.set("result", response);
			writeLine(resp.toString());
		} catch (IOException e) {
			//todo: handle exception
		}
	}

	private void writeLine(String json) throws IOException {
		stdout.write(json);
		stdout.newLine();
		stdout.flush();
	}
}
