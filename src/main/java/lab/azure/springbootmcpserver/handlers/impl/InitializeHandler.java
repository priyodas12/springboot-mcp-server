package lab.azure.springbootmcpserver.handlers.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import lab.azure.springbootmcpserver.dispatcher.McpResponseWriter;
import lab.azure.springbootmcpserver.handlers.McpMessageHandler;
import lab.azure.springbootmcpserver.model.ProductRequest;
import lab.azure.springbootmcpserver.model.ProductResponse;
import lab.azure.springbootmcpserver.service.ProductService;

public class InitializeHandler implements McpMessageHandler {

	private final ProductService productService;
	private final McpResponseWriter writer;
	private final ObjectMapper mapper = new ObjectMapper();

	public InitializeHandler(ProductService productService, McpResponseWriter writer) {
		this.productService = productService;
		this.writer = writer;
	}

	@Override
	public void handleMessage(JsonNode request, JsonNode idNode) {
		ProductResponse productResponse = productService.createProducts(
				ProductRequest.builder().productCount(10).productOrigin("India").build());
		ObjectNode result = mapper.createObjectNode();
		result.set("products", mapper.valueToTree(productResponse));
		writer.writeResponse(idNode, result);
	}
}
