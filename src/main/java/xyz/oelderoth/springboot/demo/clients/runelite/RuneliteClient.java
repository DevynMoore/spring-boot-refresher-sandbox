package xyz.oelderoth.springboot.demo.clients.runelite;

import java.util.List;
import java.util.Optional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import xyz.oelderoth.springboot.demo.clients.runelite.dto.RuneliteItemMappingDto;

@Slf4j
@Component
public class RuneliteClient
{
	private final String MAPPING_ENDPOINT = "/api/v1/osrs/mapping";

	@Autowired
	@Qualifier("runeliteRestClient")
	private RestClient client;

	public Optional<RuneliteItemMappingDto> getItemMapping(int itemId) {
		log.debug("Retrieving item mapping for item: {}", itemId);

		var response = client.get().uri(MAPPING_ENDPOINT).retrieve().toEntity(new ParameterizedTypeReference<List<RuneliteItemMappingDto>>() {});
		if (response.getStatusCode() != HttpStatus.OK) {
			return Optional.empty();
		}

		return Optional.ofNullable(response.getBody())
			.flatMap(it -> it.stream().filter((mapping) -> mapping.id() == itemId).findFirst());
	}
}
