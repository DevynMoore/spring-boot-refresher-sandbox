package xyz.oelderoth.springboot.demo.clients.runelite.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ItemMappingResponse(
	int id,
	String name,
	String examine,
	boolean members,
	int value,
	int highalch,
	int lowalch,
	int buyLimit
) {}
