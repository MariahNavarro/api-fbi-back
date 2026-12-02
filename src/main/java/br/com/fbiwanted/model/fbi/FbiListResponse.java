package br.com.fbiwanted.model.fbi;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record FbiListResponse(
        @JsonProperty("items") List<FbiWantedItem> items
) {
}
