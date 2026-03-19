package xyz.oelderoth.springboot.demo.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Data
@Configuration
@ConfigurationProperties(prefix = "runelite")
public class RuneliteConfig
{
	private String host;

	@Bean
	public RestClient runeliteRestClient(RestClient.Builder builder) {
		return builder.baseUrl(host).build();
	}
}
