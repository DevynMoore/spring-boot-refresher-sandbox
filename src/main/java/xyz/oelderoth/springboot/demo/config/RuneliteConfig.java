package xyz.oelderoth.springboot.demo.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import xyz.oelderoth.springboot.demo.clients.runelite.RuneliteClient;

@Configuration
@ConfigurationProperties(prefix = "runelite")
public class RuneliteConfig
{
	private String host;

	@Bean
	public RestClient runeliteClient(RestClient.Builder builder) {
		return builder.baseUrl(host).build();
	}
}
