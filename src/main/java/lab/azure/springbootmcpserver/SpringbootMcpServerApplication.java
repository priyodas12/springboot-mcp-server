package lab.azure.springbootmcpserver;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.fasterxml.jackson.databind.ObjectMapper;

import lab.azure.springbootmcpserver.dispatcher.McpRequestDispatcher;
import lab.azure.springbootmcpserver.dispatcher.McpResponseWriter;
import lab.azure.springbootmcpserver.handlers.impl.InitializeHandler;
import lab.azure.springbootmcpserver.handlers.impl.ListProductsHandler;
import lab.azure.springbootmcpserver.service.ProductService;
import lombok.extern.log4j.Log4j2;

@Log4j2
@SpringBootApplication
public class SpringbootMcpServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootMcpServerApplication.class, args);
	}

	@Bean
	CommandLineRunner mcpRunner(ProductService productService) {
		return args -> {
			try (BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
					BufferedWriter stdout = new BufferedWriter(new OutputStreamWriter(System.out))) {

				ObjectMapper mapper = new ObjectMapper();

				McpResponseWriter writer = new McpResponseWriter(stdout, mapper);

				McpRequestDispatcher dispatcher = new McpRequestDispatcher(writer, mapper);
				
				dispatcher.registerHandler("mcp.initialize", new InitializeHandler(productService, writer));
				dispatcher.registerHandler("list_products",
						new ListProductsHandler(productService, writer));

				String line;
				while ((line = stdin.readLine()) != null) {
					dispatcher.handle(line);
				}
			}
		};
	}
}
