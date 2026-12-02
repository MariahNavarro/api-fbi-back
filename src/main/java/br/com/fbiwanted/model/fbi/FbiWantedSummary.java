package br.com.fbiwanted.model.fbi;

import com.fasterxml.jackson.annotation.JsonProperty;

public record FbiWantedSummary(
        @JsonProperty("uid") String uid,
        @JsonProperty("title") String title,
        @JsonProperty("description") String description,
        @JsonProperty("reward_text") String rewardText,
        @JsonProperty("imageUrl") String imageUrl
) {
}
