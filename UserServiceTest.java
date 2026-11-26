package com.exemplo.testes;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

// Testes unitários: o UserService é testado sozinho, com o repositório simulado (mock).
// Nenhum banco de dados e nenhum Spring são usados aqui.
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    // ---------- Teste de exceção ----------
    @Test
    void getUserById_deveLancarUserNotFoundException_quandoUsuarioNaoExiste() {
        // O mock simula um repositório que não encontra nada para o id 99
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        UserNotFoundException excecao = assertThrows(
                UserNotFoundException.class,
                () -> userService.getUserById(99L));

        assertThat(excecao.getMessage()).contains("99");
        verify(userRepository).findById(99L);
    }

    // ---------- Teste com mock: when().thenReturn() e verify() ----------
    @Test
    void getUserById_deveRetornarUsuario_quandoUsuarioExiste() {
        User usuario = new User(1L, "Maria Silva", "maria@email.com");
        when(userRepository.findById(1L)).thenReturn(Optional.of(usuario));

        User resultado = userService.getUserById(1L);

        assertThat(resultado.getId()).isEqualTo(1L);
        assertThat(resultado.getName()).isEqualTo("Maria Silva");
        assertThat(resultado.getEmail()).isEqualTo("maria@email.com");

        // verify: confirma que o repositório foi chamado com o id correto...
        verify(userRepository).findById(1L);
        // ...e que o serviço não fez nenhuma outra chamada ao repositório
        verifyNoMoreInteractions(userRepository);
    }
}
