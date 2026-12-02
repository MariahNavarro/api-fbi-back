package br.com.fbiwanted.model.fbi;

import com.fasterxml.jackson.annotation.JsonProperty;

public record FbiImage(
        @JsonProperty("original") String original
) {
}
