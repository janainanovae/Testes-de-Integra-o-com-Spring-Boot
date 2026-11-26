package com.exemplo.testes;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

// Teste de integração: sobe a aplicação Spring completa (controller, serviço, repositório e banco H2 em memória)
// e simula requisições HTTP com o MockMvc.
@SpringBootTest
@AutoConfigureMockMvc
class UserControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void limparBanco() {
        // Cada teste começa com a tabela vazia, para um não interferir no outro
        userRepository.deleteAll();
    }

    @Test
    void getUserById_deveRetornarUsuario_quandoIdExiste() throws Exception {
        User salvo = userRepository.save(new User("Maria Silva", "maria@email.com"));

        mockMvc.perform(get("/users/{id}", salvo.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(salvo.getId().intValue()))
                .andExpect(jsonPath("$.name").value("Maria Silva"))
                .andExpect(jsonPath("$.email").value("maria@email.com"));
    }

    @Test
    void getUserById_deveRetornar404_quandoIdNaoExiste() throws Exception {
        mockMvc.perform(get("/users/{id}", 9999L))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.mensagem").value(containsString("9999")));
    }
}
