package xyz.oelderoth.springboot.demo.clients.runelite;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import xyz.oelderoth.springboot.demo.clients.runelite.dto.RuneliteItemMappingDto;
import xyz.oelderoth.springboot.demo.clients.runelite.dto.RuneliteLatestPriceDto;
import xyz.oelderoth.springboot.demo.clients.runelite.dto.RuneliteLatestPriceResponseDto;

@Slf4j
@Component
public class RuneliteClient
{
	private final String MAPPING_ENDPOINT = "/api/v1/osrs/mapping";
	private final String LATEST_PRICE_ENDPOINT = "/api/v1/osrs/latest";

	@Autowired
	@Qualifier("runeliteRestClient")
	private RestClient client;

	public Optional<RuneliteItemMappingDto> getItemMapping(int itemId) {
		log.debug("Retrieving item mapping for item: {}", itemId);

		var response = client.get().uri(MAPPING_ENDPOINT).retrieve().toEntity(new ParameterizedTypeReference<List<RuneliteItemMappingDto>>() {});
		if (response.getStatusCode() != HttpStatus.OK) {
			log.error("Received StatusCode {} from Runelite API while retrieving mapping", response.getStatusCode());
			return Optional.empty();
		}

		return Optional.ofNullable(response.getBody())
			.flatMap(it -> it.stream().filter((mapping) -> mapping.id() == itemId).findFirst());
	}

	public Optional<RuneliteLatestPriceDto> getLatestPrice(int itemId) {
		log.debug("Retrieving latest price for item: {}", itemId);

		var response = client.get().uri(LATEST_PRICE_ENDPOINT).retrieve().toEntity(new ParameterizedTypeReference<RuneliteLatestPriceResponseDto>() {});
		if (response.getStatusCode() != HttpStatus.OK) {
			log.error("Received StatusCode {} from Runelite API while retrieving latest price", response.getStatusCode());
			return Optional.empty();
		}

		var stringId = String.valueOf(itemId);

		return Optional.ofNullable(response.getBody())
			.map(it -> it.data().get(stringId));
	}
}
