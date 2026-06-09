package br.com.fiap3esa.orbitalwatch.domain.leitura;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity(name = "Leitura")
@Table(name = "leituras")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Leitura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long sensorId;
    private Double valor;
    private String unidade;
    private LocalDateTime registradaEm;
    private Boolean anomalia;
    private String observacao;

    public Leitura(DadosRegistroLeitura dados, boolean isAnomalia) {
        this.sensorId = dados.sensorId();
        this.valor = dados.valor();
        this.unidade = dados.unidade();
        this.registradaEm = LocalDateTime.now();
        this.anomalia = isAnomalia;
        this.observacao = isAnomalia ? "Valor fora dos limites operacionais" : null;
    }
}
