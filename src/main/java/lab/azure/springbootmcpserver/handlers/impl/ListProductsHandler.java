package lab.azure.springbootmcpserver.handlers.impl;

import java.util.List;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import lab.azure.springbootmcpserver.dispatcher.McpResponseWriter;
import lab.azure.springbootmcpserver.handlers.McpMessageHandler;
import lab.azure.springbootmcpserver.model.Product;
import lab.azure.springbootmcpserver.service.ProductService;

public class ListProductsHandler implements McpMessageHandler {

	private final ProductService productService;
	private final McpResponseWriter writer;
	private final ObjectMapper mapper = new ObjectMapper();


	public ListProductsHandler(ProductService productService, McpResponseWriter writer) {
		this.productService = productService;
		this.writer = writer;
	}

	@Override
	public void handleMessage(JsonNode request, JsonNode idNode) {
		List<Product> productList = productService.getNewlyCreatedProducts();
		ObjectNode result = mapper.createObjectNode();
		result.set("products", mapper.valueToTree(productList));
		writer.writeResponse(idNode, result);
	}
}
