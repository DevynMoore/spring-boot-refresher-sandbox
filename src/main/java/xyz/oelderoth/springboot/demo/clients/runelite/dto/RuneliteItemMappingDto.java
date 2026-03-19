package xyz.oelderoth.springboot.demo.clients.runelite.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.annotation.Nullable;

@JsonIgnoreProperties(ignoreUnknown = true)
public record RuneliteItemMappingDto(
	int id,
	String name,
	String examine,
	boolean members,
	@Nullable Integer value,
	@Nullable Integer highalch,
	@Nullable Integer lowalch,
	@Nullable Integer buyLimit
) {}
