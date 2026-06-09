package br.com.fiap3esa.orbitalwatch;

import br.com.fiap3esa.orbitalwatch.domain.satelite.*;
import br.com.fiap3esa.orbitalwatch.service.SateliteService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SateliteServiceTest {

    @Mock
    private SateliteRepository repository;

    @InjectMocks
    private SateliteService service;

    @Test
    @DisplayName("Deve lançar SateliteNotFoundException ao buscar ID inexistente")
    void develancarExcecaoQuandoSateliteNaoEncontrado() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(SateliteNotFoundException.class,
                () -> service.detalharSatelite(99L));
    }

    @Test
    @DisplayName("Deve cadastrar satélite e retornar DTO com ID gerado")
    void deveCadastrarSateliteComSucesso() {
        var dados = new DadosCadastroSatelite(
                "TesteSat-1", "99999", 600.0, 97.5,
                TipoSatelite.OBSERVACAO_TERRESTRE, LocalDateTime.now());

        var satelite = new Satelite(dados);
        when(repository.save(any(Satelite.class))).thenReturn(satelite);

        var resultado = service.cadastrarSatelite(dados);

        assertNotNull(resultado);
        assertEquals("TesteSat-1", resultado.nome());
        verify(repository, times(1)).save(any(Satelite.class));
    }
}
