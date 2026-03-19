package xyz.oelderoth.springboot.demo;

import io.micrometer.core.annotation.Timed;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import xyz.oelderoth.springboot.demo.dto.ItemMapping;

@SpringBootApplication
@RestController
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@GetMapping("/demo")
	public String demo(@RequestParam(value = "name", defaultValue = "user") String name) {
		return String.format("Hello, %s!", name);
	}

	@GetMapping("/item")
	@Timed(value = "endpoint.response", extraTags = "item")
	public ResponseEntity<ItemMapping> item(@RequestParam(value = "id") int itemId) {
		return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
	}
}
