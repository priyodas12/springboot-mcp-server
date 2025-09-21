package lab.azure.springbootmcpserver.model;

import java.math.BigInteger;
import java.util.Date;
import java.util.UUID;

import org.bson.codecs.pojo.annotations.BsonId;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import lab.azure.springbootmcpserver.jackson.UUIDDeserializer;
import lab.azure.springbootmcpserver.jackson.UUIDSerializer;
import lombok.Builder;
import lombok.Data;

@Builder
@Document(collection = "e_com_products")
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Product {

	@BsonId
	private String id;
	@JsonDeserialize(using = UUIDDeserializer.class)
	@JsonSerialize(using = UUIDSerializer.class)
	private UUID qrCode;
	private String name;
	private String description;
	private String category;
	private String brand;
	private String color;
	private String size;
	private BigInteger price;
	private String imageUrl;
	private Date createTime;
	private Date updateTime;
	private String origin;
	private Long totalSoldCount;

}
