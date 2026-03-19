package xyz.oelderoth.springboot.demo.clients.runelite.dto;

import java.util.Map;

public record RuneliteLatestPriceResponseDto(Map<String, RuneliteLatestPriceDto> data) {}
