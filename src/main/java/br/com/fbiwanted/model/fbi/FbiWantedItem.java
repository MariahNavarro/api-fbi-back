package br.com.fbiwanted.model.fbi;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record FbiWantedItem(
        @JsonProperty("uid") String uid,
        @JsonProperty("title") String title,
        @JsonProperty("description") String description,
        @JsonProperty("reward_text") String rewardText,
        @JsonProperty("images") List<FbiImage> images
) {
}
