package xyz.oelderoth.springboot.demo.clients.runelite;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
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

	public Optional<Map<Integer, RuneliteItemMappingDto>> getItemMappings() {
		log.debug("Retrieving all item mapping from Runelite API");

		var response = client.get().uri(MAPPING_ENDPOINT).retrieve().toEntity(new ParameterizedTypeReference<List<RuneliteItemMappingDto>>() {});
		if (response.getStatusCode() != HttpStatus.OK) {
			log.error("Received from Runelite API while retrieving all mappings, statusCode={}", response.getStatusCode());
			return Optional.empty();
		}

		return Optional.ofNullable(response.getBody())
			.map(it ->
				it.stream().collect(
					Collectors.toMap(RuneliteItemMappingDto::id, Function.identity())
				)
			);
	}

	public Optional<RuneliteLatestPriceResponseDto> getLatestPrices() {
		log.debug("Retrieving latest price from Runelite API for all items");

		var response = client.get().uri(LATEST_PRICE_ENDPOINT).retrieve().toEntity(new ParameterizedTypeReference<RuneliteLatestPriceResponseDto>() {});
		if (response.getStatusCode() != HttpStatus.OK) {
			log.error("Received error from Runelite API while retrieving all latest price, statusCode={}", response.getStatusCode());
			return Optional.empty();
		}

		return Optional.ofNullable(response.getBody());
	}

	public Optional<RuneliteItemMappingDto> getItemMapping(int itemId) {
		var mappings = getItemMappings();
		return mappings.map(it -> it.get(itemId));
	}


	public Optional<RuneliteLatestPriceDto> getLatestPrice(int itemId) {
		var prices = getLatestPrices();
		return prices.map(it -> it.data().get(String.valueOf(itemId)));
	}
}
