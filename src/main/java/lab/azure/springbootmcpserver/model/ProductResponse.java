package lab.azure.springbootmcpserver.model;


import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProductResponse {

	private List<String> productIds;

}
