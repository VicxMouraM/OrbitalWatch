package br.com.fiap3esa.orbitalwatch.domain.sensor;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity(name = "Sensor")
@Table(name = "sensores")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Sensor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", columnDefinition = "VARCHAR(30)")
    private TipoSensor tipo;

    private Double limiteMinimo;
    private Double limiteMaximo;
    private String unidade;

    private Long sateliteId;

    private boolean ativo;

    public Sensor(DadosCadastroSensor dados) {
        this.nome = dados.nome();
        this.tipo = dados.tipo();
        this.limiteMinimo = dados.limiteMinimo();
        this.limiteMaximo = dados.limiteMaximo();
        this.unidade = dados.unidade();
        this.sateliteId = dados.sateliteId();
        this.ativo = true;
    }

    public void atualizarInformacoes(DadosAtualizacaoSensor dados) {
        if (dados.nome() != null && !dados.nome().isBlank()) {
            this.nome = dados.nome();
        }
        if (dados.limiteMinimo() != null) {
            this.limiteMinimo = dados.limiteMinimo();
        }
        if (dados.limiteMaximo() != null) {
            this.limiteMaximo = dados.limiteMaximo();
        }
    }

    public void desativar() {
        this.ativo = false;
    }

    public boolean isValorAnomalico(Double valor) {
        return valor < this.limiteMinimo || valor > this.limiteMaximo;
    }
}
