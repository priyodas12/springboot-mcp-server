package lab.azure.springbootmcpserver.model;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class ProductRequest {

	int productCount;
	String productOrigin;

}
