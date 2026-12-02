package br.com.fbiwanted.service;

import br.com.fbiwanted.model.fbi.FbiListResponse;
import br.com.fbiwanted.model.fbi.FbiWantedItem;
import br.com.fbiwanted.model.fbi.FbiWantedSummary;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Optional;

@Service
public class FbiApiService {

    private final RestClient fbiRestClient;

    public FbiApiService(RestClient fbiRestClient) {
        this.fbiRestClient = fbiRestClient;
    }

    public List<FbiWantedSummary> listarExternos() {
        FbiListResponse response = fbiRestClient.get()
                .uri("/wanted/v1/list")
                .retrieve()
                .body(FbiListResponse.class);

        if (response == null || response.items() == null) {
            return List.of();
        }

        return response.items().stream()
                .map(this::simplificar)
                .toList();
    }

    private FbiWantedSummary simplificar(FbiWantedItem item) {
        String imageUrl = Optional.ofNullable(item.images())
                .filter(images -> !images.isEmpty())
                .map(images -> images.get(0).original())
                .orElse(null);

        return new FbiWantedSummary(
                item.uid(),
                item.title(),
                item.description(),
                item.rewardText(),
                imageUrl
        );
    }
}
