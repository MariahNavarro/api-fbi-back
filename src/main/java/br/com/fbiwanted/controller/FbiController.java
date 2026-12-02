package br.com.fbiwanted.controller;

import br.com.fbiwanted.model.fbi.FbiWantedSummary;
import br.com.fbiwanted.service.FbiApiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/fbi")
public class FbiController {

    private final FbiApiService fbiApiService;

    public FbiController(FbiApiService fbiApiService) {
        this.fbiApiService = fbiApiService;
    }

    @GetMapping("/externo")
    public ResponseEntity<List<FbiWantedSummary>> listarExternos() {
        return ResponseEntity.ok(fbiApiService.listarExternos());
    }
}
