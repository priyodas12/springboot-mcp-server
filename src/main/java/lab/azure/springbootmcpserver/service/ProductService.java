package lab.azure.springbootmcpserver.service;


import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

import org.bson.Document;
import org.springframework.stereotype.Service;

import com.github.javafaker.Faker;
import com.mongodb.MongoException;
import com.mongodb.client.AggregateIterable;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.result.InsertManyResult;

import lab.azure.springbootmcpserver.model.Product;
import lab.azure.springbootmcpserver.model.ProductRequest;
import lab.azure.springbootmcpserver.model.ProductResponse;
import lombok.extern.log4j.Log4j2;

@Log4j2
@Service
public class ProductService {

	private final Faker faker;

	private final MongoCollection<Document> productCollection;

	public ProductService(MongoClient mongoClient, Faker faker) {
		MongoDatabase mongoDatabase = mongoClient.getDatabase("products");
		this.productCollection = mongoDatabase.getCollection("e_com_products");
		this.faker = faker;
	}

	public Date getRandomDate(Date startDate, Date endDate) {
		long startMillis = startDate.getTime();
		long endMillis = endDate.getTime();

		long randomMillis = ThreadLocalRandom.current().nextLong(startMillis, endMillis);

		return new Date(randomMillis);
	}

	// latest top sold products
	public List<Product> getTopSoldProducts() {
		log.info("{ getTopSoldProducts } starting - fetching top sold products at : {}",
				LocalDateTime.now());
		try {
			List<Product> topSoldProducts = new ArrayList<>();

			AggregateIterable<Document> results = productCollection.aggregate(Arrays.asList(
					new Document("$sort", new Document("totalSoldCount", -1)),
					new Document("$limit", 10),
					new Document("$project", new Document("totalSoldCount", 1)
							.append("qrCode", 1)
							.append("name", 1)
							.append("description", 1)
					)));

			results.forEach(document -> {

				topSoldProducts.add(Product.builder()
						.description(document.getString("description"))
						.qrCode(UUID.fromString(document.getString("qrCode")))
						.name(document.getString("name"))
						.totalSoldCount(Long.valueOf(document.getInteger("totalSoldCount")))
						.build());
			});
			return topSoldProducts;
		} catch (MongoException e) {
			log.error("{ getTopSoldProducts } exception - while fetching top sold products at : {}, {}",
					LocalDateTime.now(), e.getMessage());
			throw new MongoException(e.getMessage());
		} finally {
			log.info("{ getTopSoldProducts } completed - fetching top sold products at : {}",
					LocalDateTime.now());
		}

	}

	// latest top newly created products
	public List<Product> getNewlyCreatedProducts() {
		log.info("{ getNewlyCreatedProducts } starting - fetching top new products at : {}",
				LocalDateTime.now());
		try {
			List<Product> newlyCreatedProducts = new ArrayList<>();

			AggregateIterable<Document> results = productCollection.aggregate(Arrays.asList(
					new Document("$sort", new Document("createTime", -1)),
					new Document("$limit", 10),
					new Document("$project", new Document("totalSoldCount", 1)
							.append("qrCode", 1)
							.append("name", 1)
							.append("createTime", 1)
							.append("updateTime", 1)
					)));

			results.forEach(document -> {

				newlyCreatedProducts.add(Product.builder()
						.qrCode(UUID.fromString(document.getString("qrCode")))
						.name(document.getString("name"))
						.createTime(document.getDate("createTime"))
						.updateTime(document.getDate("updateTime"))
						.totalSoldCount(Long.valueOf(document.getInteger("totalSoldCount")))
						.build());
			});
			return newlyCreatedProducts;
		} catch (MongoException e) {
			log.error(
					"{ getNewlyCreatedProducts } exception - while fetching top new products at : {}, {}",
					LocalDateTime.now(), e.getMessage());
			throw new MongoException(e.getMessage());
		} finally {
			log.info("{ getNewlyCreatedProducts } completed - fetching top new products at : {}",
					LocalDateTime.now());
		}
	}

	// find product by color
	public List<Product> getColorProducts(String color) {
		log.info("{ getColorProducts } starting - fetching products of color : {} at: {}", color,
				LocalDateTime.now());
		try {
			List<Product> colorProducts = new ArrayList<>();

			productCollection.find(new Document("color", color)).forEach(document -> {
				colorProducts.add(Product.builder()
						.qrCode(UUID.fromString(document.getString("qrCode")))
						.name(document.getString("name"))
						.color(document.getString("color"))
						.build());
			});
			return colorProducts;
		} catch (MongoException e) {
			log.error(
					"{ getColorProducts } exception - while fetching products color; {} at : {}, {}", color,
					LocalDateTime.now(), e.getMessage());
			throw new MongoException(e.getMessage());
		} finally {
			log.info("{ getColorProducts } completed - fetching products of color: {} at : {}", color,
					LocalDateTime.now());
		}
	}

	// find product by origin
	public List<Product> getProductsByOrigin(String origin) {
		log.info("{ getProductsByOrigin } starting - fetching products from origin : {} at: {}", origin,
				LocalDateTime.now());
		try {
			List<Product> productsFromOrigin = new ArrayList<>();

			productCollection.find(new Document("origin", origin)).forEach(document -> {
				productsFromOrigin.add(Product.builder()
						.qrCode(UUID.fromString(document.getString("qrCode")))
						.name(document.getString("name"))
						.color(document.getString("color"))
						.build());
			});
			return productsFromOrigin;
		} catch (MongoException e) {
			log.error(
					"{ getProductsByOrigin } exception - while fetching  products from origin : {} at: {}, ex: {}",
					origin,
					LocalDateTime.now(), e.getMessage());
			throw new MongoException(e.getMessage());
		} finally {
			log.info("{ getProductsByOrigin } completed - fetching products from origin : {} at: {}",
					origin,
					LocalDateTime.now());
		}
	}

	// create some product: count
	public ProductResponse createProducts(ProductRequest productRequest) {
		List<String> idList = new ArrayList<>();
		try {
			log.info("{ createProduct } starting - creating products count:  {}  at : {}",
					productRequest.getProductCount(),
					LocalDateTime.now());
			List<Document> products = new ArrayList<>();
			for (int i = 0; i < productRequest.getProductCount(); i++) {
				Date randomDate = getRandomDate(new Date(1417451376), new Date());
				Document document = new Document();
				document.put("name", faker.funnyName().name());
				document.put("description", faker.name().fullName());
				document.put("totalSoldCount", faker.number().numberBetween(1, 1000));
				document.put("qrCode", UUID.randomUUID().toString());
				document.put("category", faker.commerce().material());
				document.put("brand", faker.commerce().productName());
				document.put("price", faker.number().numberBetween(1, 10000));
				document.put("color", faker.commerce().color());
				document.put("imageUrl", faker.avatar().image());
				document.put("createTime", randomDate);
				document.put("updateTime", Date.from(randomDate.toInstant().plus(100, ChronoUnit.MINUTES)));
				document.put("origin", productRequest.getProductOrigin());
				products.add(document);
			}

			InsertManyResult result = productCollection.insertMany(products);
			log.info("{ createProduct } completed - creating products count:  {}  at : {}",
					productRequest.getProductCount(),
					LocalDateTime.now());
			result.getInsertedIds().forEach((index, idValue) -> {
				log.info("{ createProduct } - Inserted product at index " + index + " has id: "
						+ idValue.asObjectId().getValue());
				idList.add(idValue.asObjectId().getValue().toString());
			});
			return ProductResponse.builder().productIds(idList).build();
		} catch (Exception e) {
			log.error("{ createProduct } exception - creating products count:  {}  at : {}",
					productRequest.getProductCount(),
					LocalDateTime.now());
			throw new RuntimeException(e);
		}
	}
}
