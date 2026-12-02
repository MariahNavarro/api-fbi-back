package br.com.fbiwanted.controller;

import br.com.fbiwanted.model.Procurado;
import br.com.fbiwanted.service.ProcuradoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProcuradoController.class)
class ProcuradoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProcuradoService service;

    @Test
    void deveCriarProcuradoComStatus201() throws Exception {
        when(service.criar(any(Procurado.class)))
                .thenReturn(new Procurado("1", null, "Nome do procurado", null, null, null, null, null));

        mockMvc.perform(post("/api/procurados")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "titulo": "Nome do procurado",
                                  "statusInvestigacao": "Em aberto"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.titulo").value("Nome do procurado"));
    }

    @Test
    void deveRejeitarCadastroSemTitulo() throws Exception {
        mockMvc.perform(post("/api/procurados")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "descricao": "Registro sem título"
                                }
                                """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void deveRetornar404QuandoProcuradoNaoExiste() throws Exception {
        when(service.buscarPorId("inexistente")).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/procurados/inexistente"))
                .andExpect(status().isNotFound());
    }
}
